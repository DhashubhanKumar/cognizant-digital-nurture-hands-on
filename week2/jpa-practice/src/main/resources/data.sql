-- Nation seed data
INSERT INTO nations (nat_code, nat_name) VALUES ('AF', 'Afghanistan');
INSERT INTO nations (nat_code, nat_name) VALUES ('AL', 'Albania');
INSERT INTO nations (nat_code, nat_name) VALUES ('DZ', 'Algeria');
INSERT INTO nations (nat_code, nat_name) VALUES ('IN', 'India');
INSERT INTO nations (nat_code, nat_name) VALUES ('US', 'United States');
INSERT INTO nations (nat_code, nat_name) VALUES ('GB', 'United Kingdom');
INSERT INTO nations (nat_code, nat_name) VALUES ('FR', 'France');
INSERT INTO nations (nat_code, nat_name) VALUES ('DE', 'Germany');
INSERT INTO nations (nat_code, nat_name) VALUES ('JP', 'Japan');
INSERT INTO nations (nat_code, nat_name) VALUES ('ZA', 'South Africa');
INSERT INTO nations (nat_code, nat_name) VALUES ('ZM', 'Zambia');
INSERT INTO nations (nat_code, nat_name) VALUES ('ZW', 'Zimbabwe');
INSERT INTO nations (nat_code, nat_name) VALUES ('DJ', 'Djibouti');
INSERT INTO nations (nat_code, nat_name) VALUES ('LU', 'Luxembourg');
INSERT INTO nations (nat_code, nat_name) VALUES ('SS', 'South Sudan');

-- Divisions seed data
INSERT INTO divisions (div_id, div_name) VALUES (1, 'Advisory');
INSERT INTO divisions (div_id, div_name) VALUES (2, 'Technology');
INSERT INTO divisions (div_id, div_name) VALUES (3, 'Strategy');

-- Competency seed data
INSERT INTO competencies (comp_id, comp_name) VALUES (1, 'Core Java');
INSERT INTO competencies (comp_id, comp_name) VALUES (2, 'Spring Framework');
INSERT INTO competencies (comp_id, comp_name) VALUES (3, 'Angular');
INSERT INTO competencies (comp_id, comp_name) VALUES (4, 'Machine Learning');
INSERT INTO competencies (comp_id, comp_name) VALUES (5, 'Cloud Computing');

-- Associates seed data
INSERT INTO associates (assoc_id, assoc_name, assoc_salary, assoc_permanent, assoc_dob, assoc_div_id) VALUES (1, 'Rohan', 58000, true, '1991-06-12', 2);
INSERT INTO associates (assoc_id, assoc_name, assoc_salary, assoc_permanent, assoc_dob, assoc_div_id) VALUES (2, 'Anjali', 65000, true, '1989-12-05', 2);
INSERT INTO associates (assoc_id, assoc_name, assoc_salary, assoc_permanent, assoc_dob, assoc_div_id) VALUES (3, 'Vikram', 49000, false, '1993-04-18', 1);
INSERT INTO associates (assoc_id, assoc_name, assoc_salary, assoc_permanent, assoc_dob, assoc_div_id) VALUES (4, 'Meera', 72000, true, '1987-08-22', 3);

-- associate_competency mapping
INSERT INTO associate_competency (ac_assoc_id, ac_comp_id) VALUES (1, 1);
INSERT INTO associate_competency (ac_assoc_id, ac_comp_id) VALUES (1, 2);
INSERT INTO associate_competency (ac_assoc_id, ac_comp_id) VALUES (2, 1);
INSERT INTO associate_competency (ac_assoc_id, ac_comp_id) VALUES (2, 3);
INSERT INTO associate_competency (ac_assoc_id, ac_comp_id) VALUES (2, 5);
INSERT INTO associate_competency (ac_assoc_id, ac_comp_id) VALUES (3, 4);
INSERT INTO associate_competency (ac_assoc_id, ac_comp_id) VALUES (4, 3);
INSERT INTO associate_competency (ac_assoc_id, ac_comp_id) VALUES (4, 5);

-- share_prices seed data
INSERT INTO share_prices (share_code, share_date, share_open, share_close, share_volume) VALUES ('FB', '2018-10-31', 155.00, 151.79, 60101300);
INSERT INTO share_prices (share_code, share_date, share_open, share_close, share_volume) VALUES ('FB', '2018-12-19', 141.21, 133.24, 57404900);
INSERT INTO share_prices (share_code, share_date, share_open, share_close, share_volume) VALUES ('FB', '2019-01-31', 165.60, 166.69, 77233600);
INSERT INTO share_prices (share_code, share_date, share_open, share_close, share_volume) VALUES ('FB', '2019-09-03', 184.00, 182.39, 9779400);
INSERT INTO share_prices (share_code, share_date, share_open, share_close, share_volume) VALUES ('FB', '2019-09-04', 184.65, 187.14, 11308000);
INSERT INTO share_prices (share_code, share_date, share_open, share_close, share_volume) VALUES ('FB', '2019-09-05', 188.53, 190.90, 13876700);
INSERT INTO share_prices (share_code, share_date, share_open, share_close, share_volume) VALUES ('FB', '2019-09-06', 190.21, 187.49, 15226800);
INSERT INTO share_prices (share_code, share_date, share_open, share_close, share_volume) VALUES ('GOOGL', '2019-04-23', 1256.64, 1270.59, 1593400);
INSERT INTO share_prices (share_code, share_date, share_open, share_close, share_volume) VALUES ('GOOGL', '2019-04-26', 1273.38, 1277.42, 1361400);
INSERT INTO share_prices (share_code, share_date, share_open, share_close, share_volume) VALUES ('GOOGL', '2019-04-29', 1280.51, 1296.20, 3618400);
INSERT INTO share_prices (share_code, share_date, share_open, share_close, share_volume) VALUES ('NFLX', '2018-12-24', 242.00, 233.88, 9547600);
INSERT INTO share_prices (share_code, share_date, share_open, share_close, share_volume) VALUES ('NFLX', '2018-12-21', 263.83, 246.39, 21397600);
INSERT INTO share_prices (share_code, share_date, share_open, share_close, share_volume) VALUES ('NFLX', '2018-12-26', 233.92, 253.67, 14402700);
