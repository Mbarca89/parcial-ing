package clases;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
        CombateTest.class,
        MochilaTest.class
})
public class VideojuegoTestSuite {
}
