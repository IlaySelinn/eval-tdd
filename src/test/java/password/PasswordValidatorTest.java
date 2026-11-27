package password;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class PasswordValidator {

    @Test
    void should_reject_password_shorter_then_8_charactere() {
        PasswordValidator validator = new PasswordValidator();

        assertThat(validator.isValid("Abc1*ef")).isFalse();
        assertThat(validator.isValid("Abc1@*fg")).isTrue();
    }


}
