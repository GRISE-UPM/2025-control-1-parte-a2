package es.grise.upm.profundizacion.subscriptionService;

import java.util.ArrayList;
import java.util.Collection;

public class SubscriptionService {

	private Collection <User> subscribers;
	
	/*
	 * Constructor
	 */
	public SubscriptionService(Delivery delivery) {
		Collection <User> subscribers = new ArrayList<User>(); 
		this.subscribers=subscribers;
		
	}

	/*
	 * Method to code
	 */
	public void addSubscriber(User user)throws NullUserException,ExistingUserException,LocalUserDoesNotHaveNullEMailException {
		if(user==null) {
			throw new NullUserException();
		}
		if (getSubscribers().contains(user)){
			throw new ExistingUserException();
		}
		if(user.getDelivery()==Delivery.LOCAL && user.getEmail()!=null) {
			throw new LocalUserDoesNotHaveNullEMailException();
		}
		getSubscribers().add(user);

	}
	
	/*
	 * Other setters & getters
	 */
	public Collection <User> getSubscribers() {
		
		return subscribers;
		
	}

    private static class NullUserException extends Exception {

        public NullUserException() {
        }
    }

    private static class ExistingUserException extends Exception {

        public ExistingUserException() {
        }
    }

    private static class LocalUserDoesNotHaveNullEMailException extends Exception {

        public LocalUserDoesNotHaveNullEMailException() {
        }
    }

}
