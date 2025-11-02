package sebas.lab.testing;

import org.junit.Test;
import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class UserServiceTest {

    @Test
    public void testGetUserName_UserExists() {
        // Crear mock de UserRepository
        UserRepository repo = mock(UserRepository.class);
        // Configurar comportamiento
        when(repo.findById("123")).thenReturn(new User("123", "Juan"));

        UserService service = new UserService(repo);
        String name = service.getUserName("123");

        assertEquals("Juan", name);
        // Verificar que findById fue llamado exactamente 1 vez con "123"
        verify(repo, times(1)).findById("123");
    }

    @Test
    public void testGetUserName_UserNotFound() {
        UserRepository repo = mock(UserRepository.class);
        when(repo.findById("999")).thenReturn(null);

        UserService service = new UserService(repo);
        try {
            service.getUserName("999");
            fail("Se esperaba IllegalArgumentException cuando el usuario no existe");
        } catch (IllegalArgumentException ex) {
            assertEquals("User not found", ex.getMessage());
        }
        verify(repo, times(1)).findById("999");
    }
}
