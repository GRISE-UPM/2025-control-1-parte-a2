package es.grise.upm.profundizacion.subscriptionService;

import java.util.ArrayList;
import java.util.Collection;

public class SubscriptionService {

	private Collection <User> subscribers;
	
	/*
	 * Constructor
	 */
	public SubscriptionService(Delivery delivery) {
		this.subscribers = new ArrayList<User>();
	}

	/*
	 * Method to code
	 */
	public void addSubscriber(User user) {
		// Caso de usuario nulo
		if(user == null){
			throw new NullUserException("El usuario no puede ser nulo");
		}

		String userEmail = user.getEmail();

		// Caso de usuario ya existente
		for(User u : subscribers){
			if(userEmail.equals(u.getEmail())){
				throw new ExistingUserException("El usuario " + userEmail + " ya estaba suscrito al servicio.");
			}
		}

		// Caso de usuario con delivery local
		if(user.getDelivery() == Delivery.LOCAL && userEmail != null){
			throw new LocalUserDoesNotHaveNullEMailException("El email del usuario debe ser nulo al ser un delivery local.");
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
