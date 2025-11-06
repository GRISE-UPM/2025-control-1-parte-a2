package es.grise.upm.profundizacion.subscriptionService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.Collection;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class SubscriptionServiceTest {

    SubscriptionService s;
	
    @BeforeEach
    public void setup(){
        s = new SubscriptionService();
    }

    @Test
    public void addSubscriberNullUserExceptionTest(){
        assertThrows(NullUserException.class, () -> s.addSubscriber(null));
    }

    @Test
    public void addSubscriberExistingUserExceptionTest(){
        User u1 = mock(User.class);
        User u2 = mock(User.class);

        when(u1.getEmail()).thenReturn("123@mail.com");
        when(u2.getEmail()).thenReturn("123@mail.com");

        s.addSubscriber(u1);
        
        assertThrows(ExistingUserException.class, () -> s.addSubscriber(u2));
    }

    @Test
    public void addSubscriberLocalUserDoesNotHaveNullEMailExceptionTest(){
        User u1 = mock(User.class);

        when(u1.getEmail()).thenReturn("123@mail.com");
        when(u1.getDelivery()).thenReturn(Delivery.LOCAL);

        assertThrows(LocalUserDoesNotHaveNullEMailException.class, () -> s.addSubscriber(u1));
    }

    @Test
    public void addSubscriberCorrectInsertionTest(){
        User u1 = mock(User.class);

        when(u1.getEmail()).thenReturn(null);
        when(u1.getDelivery()).thenReturn(Delivery.LOCAL);

        s.addSubscriber(u1);

        Collection<User> c = s.getSubscribers();

        assertEquals(1, c.size());
        assertTrue(c.contains(u1));
    }
}
