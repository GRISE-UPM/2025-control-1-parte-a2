package es.grise.upm.profundizacion.subscriptionService;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class SubscriptionServiceTest {

	@Test
	void subscriptionServiceNuevoNoTieneUsuarios() {
		SubscriptionService subscriptionService = new SubscriptionService();
		assertEquals(0, subscriptionService.getSubscribers().size());
	}

	@Test
	void usuarioNuloNoSePuedeMeterEnSuscriptores() {
		SubscriptionService subscriptionService = new SubscriptionService();
		assertThrows(NullUserException.class, () -> subscriptionService.addSubscriber(null));
	}

	@Test
	void noHayRepetidosEnSuscriptores() throws NullUserException, LocalUserDoesNotHaveNullEMailException, ExistingUserException {
		SubscriptionService subscriptionService = new SubscriptionService();
		User user = mock(User.class);
		when(user.getEmail()).thenReturn("a@a.a");
		subscriptionService.addSubscriber(user);
		assertThrows(ExistingUserException.class, () -> subscriptionService.addSubscriber(user));
	}

	@Test
	void siElDeliveryEsLocalElEmailDebeSerNulo() {
		SubscriptionService subscriptionService = new SubscriptionService();
		User user = mock(User.class);
		when(user.getEmail()).thenReturn("a@a.a");
		when(user.getDelivery()).thenReturn(Delivery.LOCAL);
		assertThrows(LocalUserDoesNotHaveNullEMailException.class, () -> subscriptionService.addSubscriber(user));
	}
}
