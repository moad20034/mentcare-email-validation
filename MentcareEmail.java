import java.util.regex.Pattern;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class MentcareEmailValidatorTest {

    private MentcareEmailValidator validator;

    @Before
    public void setUp() {
        validator = new MentcareEmailValidator();
    }

    @Test
    public void acceptsValidAddresses() {
        assertTrue(validator.isValidEmail("moad@example.com"));
        assertTrue(validator.isValidEmail("sara.ali@clinic.org"));
    }

    @Test
    public void rejectsMissingEmailParts() {
        assertFalse(validator.isValidEmail("moad.example.com"));
        assertFalse(validator.isValidEmail("moad@example"));
        assertFalse(validator.isValidEmail(""));
        assertFalse(validator.isValidEmail(null));
    }

    @Test
    public void rejectsSpacesAndExtraAtSign() {
        assertFalse(validator.isValidEmail(" moad@example.com "));
        assertFalse(validator.isValidEmail("moad ali@example.com"));
        assertFalse(validator.isValidEmail("moad@@example.com"));
    }

    @Test
    public void rejectsInvalidDotPositions() {
        assertFalse(validator.isValidEmail("moad..ali@example.com"));
        assertFalse(validator.isValidEmail("moad@example..com"));
        assertFalse(validator.isValidEmail("moad@.example.com"));
    }
}

class MentcareEmailValidator {

    // Simple email format check for the Mentcare assignment.
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
        "^[A-Za-z0-9_+%-]+(?:\\.[A-Za-z0-9_+%-]+)*@[A-Za-z0-9-]+(?:\\.[A-Za-z0-9-]+)*\\.[A-Za-z]{2,}$"
    );

    public boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }
        if (!email.equals(email.trim())) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email).matches();
    }
}
