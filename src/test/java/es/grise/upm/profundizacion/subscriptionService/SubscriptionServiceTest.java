package es.grise.upm.profundizacion.subscriptionService;


import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;


public class SubscriptionServiceTest {
    @Test
    void userNull(){
        es.grise.upm.profundizacion.subscriptionService.SubscriptionService service = new es.grise.upm.profundizacion.subscriptionService.SubscriptionService();
        User user=null;
        assertThrows(SubscriptionService.NullUserException.class, () -> service.addSubscriber(user));

    }

	@Test
    void userExists(){
        es.grise.upm.profundizacion.subscriptionService.SubscriptionService service = new es.grise.upm.profundizacion.subscriptionService.SubscriptionService();
        User user=new User();
        try {
            service.addSubscriber(user);
        } catch (SubscriptionService.NullUserException ex) {
        } catch (SubscriptionService.ExistingUserException ex) {
        } catch (SubscriptionService.LocalUserDoesNotHaveNullEMailException ex) {
        }
        assertThrows(SubscriptionService.ExistingUserException.class, () -> service.addSubscriber(user));
    }



}
