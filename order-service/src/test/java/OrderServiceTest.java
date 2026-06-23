import com.wallet.client.UserClient;
import com.wallet.dto.User;
import com.wallet.service.OrderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

@SpringBootTest
class OrderServiceTest {
    @MockBean
    private UserClient userClient;
    @Autowired
    private OrderService orderService;
    @Test
    void testPlaceOrderSuccess() {
        User user = new User();
        user.setId(1L);
        user.setUsername("shivani");
        when(userClient.getUser(1L)).thenReturn(user);
        String result = orderService.placeOrder(1L);
        assertTrue(result.contains("shivani"));
    }
    @Test
    void testFallback() {
        when(userClient.getUser(1L))
                .thenThrow(new RuntimeException());
        String result = orderService.placeOrder(1L);
        assertTrue(result.contains("Fallback"));
    }
}