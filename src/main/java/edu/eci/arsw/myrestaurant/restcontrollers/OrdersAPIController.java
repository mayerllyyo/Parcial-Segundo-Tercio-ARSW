package edu.eci.arsw.myrestaurant.restcontrollers;

import edu.eci.arsw.myrestaurant.model.Order;
import edu.eci.arsw.myrestaurant.services.RestaurantOrderServices;
import edu.eci.arsw.myrestaurant.services.OrderServicesException;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrdersAPIController {
    
    @Autowired
    private RestaurantOrderServices orderServices;
    
    @RequestMapping(method = RequestMethod.GET)
    public ResponseEntity<?> getAllOrders() {
        try {
            Set<Integer> tables = orderServices.getTablesWithOrders();
            Map<String, Object> response = new HashMap<>();
            
            for (Integer tableNumber : tables) {
                Order order = orderServices.getTableOrder(tableNumber);
                int total = orderServices.calculateTableBill(tableNumber);
                
                Map<String, Object> orderData = new HashMap<>();
                orderData.put("order", order);
                orderData.put("total", total);
                
                response.put("table" + tableNumber, orderData);
            }
            
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (OrderServicesException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
    }
}