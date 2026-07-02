-- =========================================================
-- PL/SQL Exercises for Friend's Bank Schema
-- =========================================================

-- =========================================================
-- Exercise 1: Control Structures
-- =========================================================

-- Scenario 1: Apply 1% rate discount to agreements of clients over 60.
DECLARE
    CURSOR c_senior_agreements IS
        SELECT a.AgreementID, a.Rate, c.Name
        FROM Agreements a
        JOIN Clients c ON a.ClientID = c.ClientID
        WHERE FLOOR(MONTHS_BETWEEN(SYSDATE, c.DOB) / 12) > 60;
BEGIN
    FOR r_agr IN c_senior_agreements LOOP
        UPDATE Agreements
        SET Rate = Rate - 1.0
        WHERE AgreementID = r_agr.AgreementID;
        
        DBMS_OUTPUT.PUT_LINE('Discount Applied: Agreement ID ' || r_agr.AgreementID || 
                             ' for ' || r_agr.Name || ' rate reduced from ' || 
                             r_agr.Rate || '% to ' || (r_agr.Rate - 1.0) || '%');
    END LOOP;
    COMMIT;
END;
/

-- Scenario 2: Promote VIP status for clients with deposit > $10,000.
DECLARE
    CURSOR c_client_promo IS
        SELECT ClientID, Name, TotalDeposit
        FROM Clients
        WHERE TotalDeposit > 10000;
BEGIN
    FOR r_cli IN c_client_promo LOOP
        UPDATE Clients
        SET VIPStatus = 1
        WHERE ClientID = r_cli.ClientID;
        
        DBMS_OUTPUT.PUT_LINE('Promo VIP: Client ' || r_cli.Name || ' (ID: ' || r_cli.ClientID || ') updated to VIP.');
    END LOOP;
    COMMIT;
END;
/

-- Scenario 3: Print alerts for agreements due in the next 30 days.
DECLARE
    CURSOR c_due_agreements IS
        SELECT a.AgreementID, a.ExpiryDate, c.Name
        FROM Agreements a
        JOIN Clients c ON a.ClientID = c.ClientID
        WHERE a.ExpiryDate BETWEEN SYSDATE AND SYSDATE + 30;
BEGIN
    DBMS_OUTPUT.PUT_LINE('--- EXPIRING AGREEMENTS NOTIFICATIONS ---');
    FOR r_due IN c_due_agreements LOOP
        DBMS_OUTPUT.PUT_LINE('Alert: Agreement ID ' || r_due.AgreementID || 
                             ' for ' || r_due.Name || ' expires on ' || 
                             TO_CHAR(r_due.ExpiryDate, 'YYYY-MM-DD'));
    END LOOP;
END;
/


-- =========================================================
-- Exercise 2: Error Handling
-- =========================================================

-- Scenario 1: ExecuteSafeWireTransfer handles fund transfers with safe rollback.
CREATE OR REPLACE PROCEDURE ExecuteSafeWireTransfer (
    p_SrcCardID IN NUMBER,
    p_DestCardID IN NUMBER,
    p_Amount     IN NUMBER
) IS
    v_SrcBal NUMBER;
    v_DestBal NUMBER;
    insufficient_funds EXCEPTION;
BEGIN
    IF p_Amount <= 0 THEN
        RAISE_APPLICATION_ERROR(-20010, 'Wire amount must be greater than zero.');
    END IF;

    BEGIN
        SELECT Balance INTO v_SrcBal FROM Cards WHERE CardID = p_SrcCardID FOR UPDATE;
    EXCEPTION
        WHEN NO_DATA_FOUND THEN
            RAISE_APPLICATION_ERROR(-20011, 'Source card does not exist.');
    END;

    BEGIN
        SELECT Balance INTO v_DestBal FROM Cards WHERE CardID = p_DestCardID FOR UPDATE;
    EXCEPTION
        WHEN NO_DATA_FOUND THEN
            RAISE_APPLICATION_ERROR(-20012, 'Destination card does not exist.');
    END;

    IF v_SrcBal < p_Amount THEN
        RAISE insufficient_funds;
    END IF;

    UPDATE Cards SET Balance = Balance - p_Amount WHERE CardID = p_SrcCardID;
    UPDATE Cards SET Balance = Balance + p_Amount WHERE CardID = p_DestCardID;

    COMMIT;
    DBMS_OUTPUT.PUT_LINE('Wire successful: ¥' || p_Amount || ' transferred.');
EXCEPTION
    WHEN insufficient_funds THEN
        ROLLBACK;
        DBMS_OUTPUT.PUT_LINE('Wire Error: Insufficient funds in card ' || p_SrcCardID);
    WHEN OTHERS THEN
        ROLLBACK;
        DBMS_OUTPUT.PUT_LINE('System Wire Failure: ' || SQLERRM);
END ExecuteSafeWireTransfer;
/

-- Scenario 2: ModifyWage updates personnel wages. Handles non-existent ID.
CREATE OR REPLACE PROCEDURE ModifyWage (
    p_PersID IN NUMBER,
    p_Percent IN NUMBER
) IS
    v_Wage NUMBER;
    pers_missing EXCEPTION;
BEGIN
    BEGIN
        SELECT Wage INTO v_Wage FROM Personnel WHERE PersonnelID = p_PersID;
    EXCEPTION
        WHEN NO_DATA_FOUND THEN
            RAISE pers_missing;
    END;

    UPDATE Personnel
    SET Wage = Wage * (1 + (p_Percent / 100))
    WHERE PersonnelID = p_PersID;

    COMMIT;
    DBMS_OUTPUT.PUT_LINE('Wage updated for Personnel ID ' || p_PersID);
EXCEPTION
    WHEN pers_missing THEN
        DBMS_OUTPUT.PUT_LINE('Error: Personnel ID ' || p_PersID || ' not found.');
    WHEN OTHERS THEN
        ROLLBACK;
        DBMS_OUTPUT.PUT_LINE('Wage Update Error: ' || SQLERRM);
END ModifyWage;
/

-- Scenario 3: RegisterNewClient inserts a new client. Prevents duplicate ID.
CREATE OR REPLACE PROCEDURE RegisterNewClient (
    p_ClientID IN NUMBER,
    p_Name     IN VARCHAR2,
    p_DOB      IN DATE,
    p_Deposit  IN NUMBER
) IS
BEGIN
    INSERT INTO Clients (ClientID, Name, DOB, TotalDeposit, AuditDate)
    VALUES (p_ClientID, p_Name, p_DOB, p_Deposit, SYSDATE);
    COMMIT;
    DBMS_OUTPUT.PUT_LINE('Client registration successful for ID ' || p_ClientID);
EXCEPTION
    WHEN DUP_VAL_ON_INDEX THEN
        DBMS_OUTPUT.PUT_LINE('Error: Client with ID ' || p_ClientID || ' already registered.');
    WHEN OTHERS THEN
        ROLLBACK;
        DBMS_OUTPUT.PUT_LINE('Registration Error: ' || SQLERRM);
END RegisterNewClient;
/


-- =========================================================
-- Exercise 3: Stored Procedures
-- =========================================================

-- Scenario 1: Apply monthly savings dividend (1.5% rate) to Gold Debit card types.
CREATE OR REPLACE PROCEDURE ProcessSavingsDividend IS
BEGIN
    UPDATE Cards
    SET Balance = Balance * 1.015
    WHERE CardType = 'Gold Debit';
    COMMIT;
    DBMS_OUTPUT.PUT_LINE('Savings dividend of 1.5% applied to all Gold Debit cards.');
END ProcessSavingsDividend;
/

-- Scenario 2: Update personnel wages based on division.
CREATE OR REPLACE PROCEDURE UpdateDivisionBonus (
    p_Div IN VARCHAR2,
    p_BonusPercent IN NUMBER
) IS
BEGIN
    UPDATE Personnel
    SET Wage = Wage * (1 + (p_BonusPercent / 100))
    WHERE Division = p_Div;
    COMMIT;
    DBMS_OUTPUT.PUT_LINE('Bonus applied to division: ' || p_Div);
END UpdateDivisionBonus;
/

-- Scenario 3: Validated wire transfer.
CREATE OR REPLACE PROCEDURE WireTransfer (
    p_SrcCardID IN NUMBER,
    p_DestCardID IN NUMBER,
    p_Amount     IN NUMBER
) IS
    v_Bal NUMBER;
BEGIN
    SELECT Balance INTO v_Bal FROM Cards WHERE CardID = p_SrcCardID;
    
    IF v_Bal < p_Amount THEN
        RAISE_APPLICATION_ERROR(-20110, 'Insufficient balance.');
    END IF;

    UPDATE Cards SET Balance = Balance - p_Amount WHERE CardID = p_SrcCardID;
    UPDATE Cards SET Balance = Balance + p_Amount WHERE CardID = p_DestCardID;
    COMMIT;
END WireTransfer;
/


-- =========================================================
-- Exercise 4: Functions
-- =========================================================

-- Scenario 1: GetYearsDiff calculates years from a date.
CREATE OR REPLACE FUNCTION GetYearsDiff (
    p_PastDate IN DATE
) RETURN NUMBER IS
BEGIN
    RETURN FLOOR(MONTHS_BETWEEN(SYSDATE, p_PastDate) / 12);
END GetYearsDiff;
/

-- Scenario 2: Compute monthly agreement installments.
CREATE OR REPLACE FUNCTION ComputeEMI (
    p_Principal IN NUMBER,
    p_Rate      IN NUMBER,
    p_Years     IN NUMBER
) RETURN NUMBER IS
    v_EMI NUMBER;
    v_MonthlyRate NUMBER;
    v_Months NUMBER;
BEGIN
    v_Months := p_Years * 12;
    v_MonthlyRate := (p_Rate / 100) / 12;
    v_EMI := p_Principal * v_MonthlyRate * POWER(1 + v_MonthlyRate, v_Months) / 
             (POWER(1 + v_MonthlyRate, v_Months) - 1);
    RETURN ROUND(v_EMI, 2);
END ComputeEMI;
/

-- Scenario 3: VerifyCardBalance returns 1/0 (represented as integer for SQL usage).
CREATE OR REPLACE FUNCTION VerifyCardBalance (
    p_CardID IN NUMBER,
    p_Sum    IN NUMBER
) RETURN NUMBER IS
    v_Bal NUMBER;
BEGIN
    SELECT Balance INTO v_Bal FROM Cards WHERE CardID = p_CardID;
    IF v_Bal >= p_Sum THEN
        RETURN 1;
    ELSE
        RETURN 0;
    END IF;
EXCEPTION
    WHEN OTHERS THEN
        RETURN 0;
END VerifyCardBalance;
/


-- =========================================================
-- Exercise 5: Triggers
-- =========================================================

-- Scenario 1: Update AuditDate when Client is updated.
CREATE OR REPLACE TRIGGER TriggerClientAudit
BEFORE UPDATE ON Clients
FOR EACH ROW
BEGIN
    :new.AuditDate := SYSDATE;
END;
/

-- Scenario 2: Audit log transaction insertion.
CREATE OR REPLACE TRIGGER AuditLogTransactions
AFTER INSERT ON Transactions_Log
FOR EACH ROW
BEGIN
    INSERT INTO SecurityAudit (TxID, Summary, AuditDate)
    VALUES (:new.LogID, 'New ' || :new.LogType || ' log processed. Value: ¥' || :new.Amount, SYSDATE);
END;
/

-- Scenario 3: Enforce card transaction rules.
CREATE OR REPLACE TRIGGER EnforceCardTxRules
BEFORE INSERT ON Transactions_Log
FOR EACH ROW
DECLARE
    v_CardBal NUMBER;
BEGIN
    IF :new.Amount <= 0 THEN
        RAISE_APPLICATION_ERROR(-20301, 'Transaction amount must be positive.');
    END IF;

    IF :new.LogType = 'Withdrawal' THEN
        SELECT Balance INTO v_CardBal FROM Cards WHERE CardID = :new.CardID;
        IF v_CardBal < :new.Amount THEN
            RAISE_APPLICATION_ERROR(-20302, 'Withdrawal rejected due to insufficient balance.');
        END IF;
    END IF;
END;
/


-- =========================================================
-- Exercise 6: Cursors
-- =========================================================

-- Scenario 1: Print log statements.
DECLARE
    CURSOR c_log IS
        SELECT t.LogID, t.Amount, t.LogType, c.CardID, cl.Name
        FROM Transactions_Log t
        JOIN Cards c ON t.CardID = c.CardID
        JOIN Clients cl ON c.ClientID = cl.ClientID;
BEGIN
    FOR r_log IN c_log LOOP
        DBMS_OUTPUT.PUT_LINE('Tx Log: ID ' || r_log.LogID || ' | Type: ' || r_log.LogType || 
                             ' | Amount: ¥' || r_log.Amount || ' | Client: ' || r_log.Name);
    END LOOP;
END;
/

-- Scenario 2: Apply card maintenance fee.
DECLARE
    CURSOR c_cards IS SELECT CardID FROM Cards FOR UPDATE;
BEGIN
    FOR r_card IN c_cards LOOP
        UPDATE Cards SET Balance = Balance - 15.00 WHERE CURRENT OF c_cards;
    END LOOP;
    COMMIT;
END;
/

-- Scenario 3: Adjust agreement interest rates.
DECLARE
    CURSOR c_agr IS SELECT AgreementID, Value, Rate FROM Agreements FOR UPDATE;
    v_Rate NUMBER;
BEGIN
    FOR r_agr IN c_agr LOOP
        IF r_agr.Value > 10000 THEN
            v_Rate := r_agr.Rate + 0.25;
        ELSE
            v_Rate := r_agr.Rate - 0.10;
        END IF;
        UPDATE Agreements SET Rate = v_Rate WHERE CURRENT OF c_agr;
    END LOOP;
    COMMIT;
END;
/


-- =========================================================
-- Exercise 7: Packages
-- =========================================================

-- Specification
CREATE OR REPLACE PACKAGE ClientManagement AS
    PROCEDURE RegisterClient(p_ID NUMBER, p_Name VARCHAR2, p_DOB DATE, p_Dep NUMBER);
    FUNCTION QueryBalance(p_ID NUMBER) RETURN NUMBER;
END ClientManagement;
/

-- Body
CREATE OR REPLACE PACKAGE BODY ClientManagement AS
    PROCEDURE RegisterClient(p_ID NUMBER, p_Name VARCHAR2, p_DOB DATE, p_Dep NUMBER) IS
    BEGIN
        INSERT INTO Clients(ClientID, Name, DOB, TotalDeposit) VALUES (p_ID, p_Name, p_DOB, p_Dep);
        COMMIT;
    END RegisterClient;

    FUNCTION QueryBalance(p_ID NUMBER) RETURN NUMBER IS
        v_Dep NUMBER;
    BEGIN
        SELECT TotalDeposit INTO v_Dep FROM Clients WHERE ClientID = p_ID;
        RETURN v_Dep;
    EXCEPTION
        WHEN NO_DATA_FOUND THEN RETURN -1;
    END QueryBalance;
END ClientManagement;
/

-- Specification
CREATE OR REPLACE PACKAGE PersonnelManagement AS
    PROCEDURE EmployStaff(p_ID NUMBER, p_Name VARCHAR2, p_Title VARCHAR2, p_Salary NUMBER, p_Div VARCHAR2);
    FUNCTION GetAnnualWage(p_ID NUMBER) RETURN NUMBER;
END PersonnelManagement;
/

-- Body
CREATE OR REPLACE PACKAGE BODY PersonnelManagement AS
    PROCEDURE EmployStaff(p_ID NUMBER, p_Name VARCHAR2, p_Title VARCHAR2, p_Salary NUMBER, p_Div VARCHAR2) IS
    BEGIN
        INSERT INTO Personnel(PersonnelID, Name, JobTitle, Wage, Division) VALUES (p_ID, p_Name, p_Title, p_Salary, p_Div);
        COMMIT;
    END EmployStaff;

    FUNCTION GetAnnualWage(p_ID NUMBER) RETURN NUMBER IS
        v_Sal NUMBER;
    BEGIN
        SELECT Wage INTO v_Sal FROM Personnel WHERE PersonnelID = p_ID;
        RETURN v_Sal * 12;
    EXCEPTION
        WHEN NO_DATA_FOUND THEN RETURN -1;
    END GetAnnualWage;
END PersonnelManagement;
/
