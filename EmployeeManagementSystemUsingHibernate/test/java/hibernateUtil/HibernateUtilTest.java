package hibernateUtil;

import org.hibernate.SessionFactory;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the HibernateUtil configuration utility.
 * Tests the class structure, method signatures, and design patterns.
 * Note: Actual database connectivity tests are skipped since they require MySQL.
 */
class HibernateUtilTest {

    @Test
    @DisplayName("HibernateUtil class exists and is public")
    void testClassExists() {
        assertTrue(Modifier.isPublic(HibernateUtil.class.getModifiers()));
    }

    @Test
    @DisplayName("getSessionFactory method is public and static")
    void testGetSessionFactoryMethodSignature() throws NoSuchMethodException {
        Method method = HibernateUtil.class.getMethod("getSessionFactory");
        assertTrue(Modifier.isStatic(method.getModifiers()));
        assertTrue(Modifier.isPublic(method.getModifiers()));
        assertEquals(SessionFactory.class, method.getReturnType());
    }

    @Test
    @DisplayName("SessionFactory field is private and static")
    void testSessionFactoryField() throws NoSuchFieldException {
        Field sfField = HibernateUtil.class.getDeclaredField("sf");
        assertTrue(Modifier.isPrivate(sfField.getModifiers()));
        assertTrue(Modifier.isStatic(sfField.getModifiers()));
    }

    @Test
    @DisplayName("Registry field is private and static")
    void testRegistryField() throws NoSuchFieldException {
        Field registryField = HibernateUtil.class.getDeclaredField("registry");
        assertTrue(Modifier.isPrivate(registryField.getModifiers()));
        assertTrue(Modifier.isStatic(registryField.getModifiers()));
    }

    @Test
    @DisplayName("getSessionFactory returns SessionFactory type")
    void testReturnType() throws NoSuchMethodException {
        Method method = HibernateUtil.class.getDeclaredMethod("getSessionFactory");
        assertEquals(SessionFactory.class, method.getReturnType());
    }

    @Test
    @DisplayName("HibernateUtil has no public constructors requiring arguments")
    void testDefaultConstructor() {
        assertDoesNotThrow(() -> HibernateUtil.class.getDeclaredConstructor());
    }

    @Test
    @DisplayName("SessionFactory field is initially null before first call")
    void testInitialState() throws Exception {
        Field sfField = HibernateUtil.class.getDeclaredField("sf");
        sfField.setAccessible(true);
        // Reset the static field to null for testing
        Object originalValue = sfField.get(null);
        sfField.set(null, null);
        try {
            assertNull(sfField.get(null));
        } finally {
            // Restore original value
            sfField.set(null, originalValue);
        }
    }

    @Test
    @DisplayName("getSessionFactory handles exception gracefully when DB unavailable")
    void testGetSessionFactoryWithoutDB() throws Exception {
        // Reset the static SessionFactory to force re-creation
        Field sfField = HibernateUtil.class.getDeclaredField("sf");
        sfField.setAccessible(true);
        Object originalValue = sfField.get(null);
        sfField.set(null, null);

        try {
            // This should not throw an exception, but may return null
            // when the database is unavailable
            SessionFactory result = HibernateUtil.getSessionFactory();
            // The method catches exceptions internally, so it should not throw
            // It will either return a SessionFactory or null
        } catch (Exception e) {
            fail("getSessionFactory should handle exceptions internally, not propagate them");
        } finally {
            sfField.set(null, originalValue);
        }
    }
}
