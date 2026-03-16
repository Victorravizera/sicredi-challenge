package base;

import config.BaseConfig;
import org.junit.jupiter.api.BeforeAll;

public class BaseTest {

    @BeforeAll
    static void setup() {
        BaseConfig.setup();
    }
}