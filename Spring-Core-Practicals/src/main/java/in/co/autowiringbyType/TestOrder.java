package in.co.autowiringbyType;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;

import in.co.autowiringbyName.Order;

public class TestOrder {
	
	public static void main(String[] args) {
		
		
		BeanFactory factory = new XmlBeanFactory(new ClassPathResource("autowireByName.xml"));
		
		Order o = factory.getBean("order", Order.class);
		
		o.order(10);
	}

}
