package es.grise.upm.profundizacion.subscriptionService;

import java.util.ArrayList;
import java.util.Collection;

public class SubscriptionService {

	private Collection <User> subscribers;
	
	/*
	 * Constructor
	 */
	public SubscriptionService(Delivery delivery) {
		subscribers = new ArrayList<>();
	}

	/*
	 * Method to code
	 */
	public void addSubscriber(User user) throws NullUserException, ExistingUserException, LocalUserDoesNotHaveNullEMailException {
		if (user == null) {
			throw new NullUserException();
		}
		boolean userAlreadyExists = subscribers.stream().anyMatch(u -> u.getEmail().equals(user.getEmail()));
		if (userAlreadyExists) {
			throw new ExistingUserException();
		}
		if (user.getDelivery() == Delivery.LOCAL && user.getEmail() != null) {
			throw new LocalUserDoesNotHaveNullEMailException();
		}
		subscribers.add(user);
	}
	
	/*
	 * Other setters & getters
	 */
	public Collection <User> getSubscribers() {
		
		return subscribers;
		
	}

}
