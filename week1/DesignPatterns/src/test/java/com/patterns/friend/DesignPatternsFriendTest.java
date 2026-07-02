package com.patterns.friend;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.patterns.friend.singleton.*;
import com.patterns.friend.factorymethod.*;
import com.patterns.friend.builder.*;
import com.patterns.friend.adapter.*;
import com.patterns.friend.decorator.*;
import com.patterns.friend.proxy.*;
import com.patterns.friend.observer.*;
import com.patterns.friend.strategy.*;
import com.patterns.friend.command.*;
import com.patterns.friend.mvc.*;
import com.patterns.friend.dependencyinjection.*;

public class DesignPatternsFriendTest {

    @Test
    public void testSingleton() {
        ConfigurationManager config1 = ConfigurationManager.getInstance();
        ConfigurationManager config2 = ConfigurationManager.getInstance();
        assertSame(config1, config2);
        assertEquals("FriendPracticeApp", config1.getSetting("app.name"));
    }

    @Test
    public void testFactoryMethod() {
        NotificationFactory factory = new EmailNotificationFactory();
        Notification notification = factory.createNotification();
        assertTrue(notification instanceof EmailNotification);
        
        NotificationFactory smsFactory = new SMSNotificationFactory();
        Notification smsNotification = smsFactory.createNotification();
        assertTrue(smsNotification instanceof SMSNotification);
    }

    @Test
    public void testBuilder() {
        UserProfile profile = new UserProfile.Builder("friend99", "friend@example.com")
                .setFirstName("John")
                .setLastName("Doe")
                .setPhone("555-0199")
                .build();
                
        assertEquals("friend99", profile.getUsername());
        assertEquals("friend@example.com", profile.getEmail());
        assertEquals("John", profile.getFirstName());
        assertEquals("Doe", profile.getLastName());
        assertEquals("555-0199", profile.getPhone());
    }

    @Test
    public void testAdapter() {
        AlipayGateway alipay = new AlipayGateway();
        MobilePaymentProcessor processor = new AlipayAdapter(alipay);
        assertNotNull(processor);
        processor.pay(88.50);
    }

    @Test
    public void testDecorator() {
        TextFormatter plain = new SimpleTextFormatter();
        TextFormatter boldItalic = new BoldDecorator(new ItalicDecorator(plain));
        
        String result = boldItalic.format("Hello");
        assertEquals("***Hello***", result);
    }

    @Test
    public void testProxy() {
        QueryExecutor executor = new ProxyQueryExecutor();
        
        long start = System.currentTimeMillis();
        executor.executeQuery("SELECT * FROM USERS");
        long firstTime = System.currentTimeMillis() - start;
        assertTrue(firstTime >= 1000, "First execution should load database connection");

        start = System.currentTimeMillis();
        executor.executeQuery("SELECT * FROM USERS");
        long secondTime = System.currentTimeMillis() - start;
        assertTrue(secondTime < 100, "Second execution should use cached results");
    }

    @Test
    public void testObserver() {
        WeatherStation station = new WeatherStation();
        MobileDisplay display = new MobileDisplay("9876543210");
        
        station.registerDisplay(display);
        station.setWeatherData(24.5, 60.2);
    }

    @Test
    public void testStrategy() {
        CartContext cart = new CartContext();
        cart.setDiscountStrategy(new StudentDiscount());
        assertEquals(85.00, cart.calculateTotal(100.00), 0.01);
        
        cart.setDiscountStrategy(new VIPDiscount());
        assertEquals(80.00, cart.calculateTotal(100.00), 0.01);
    }

    @Test
    public void testCommand() {
        SmartAC ac = new SmartAC();
        ACRemote remote = new ACRemote();
        
        remote.setCommand(new ACCoolCommand(ac));
        remote.pressButton();
        assertEquals("COOL", ac.getMode());
        
        remote.setCommand(new ACWarmCommand(ac));
        remote.pressButton();
        assertEquals("HEAT", ac.getMode());
    }

    @Test
    public void testMVC() {
        Product model = new Product("P001", "Coffee Mug", 12.99);
        ProductView view = new ProductView();
        ProductController controller = new ProductController(model, view);
        
        assertEquals("Coffee Mug", controller.getProductName());
        controller.setProductPrice(14.50);
        assertEquals(14.50, model.getPrice());
        controller.updateView();
    }

    @Test
    public void testDependencyInjection() {
        MessageService messageService = new EmailMessageServiceImpl();
        UserNotifier notifier = new UserNotifier(messageService);
        notifier.notifyUser("Hi there!", "friend@test.com");
    }
}
