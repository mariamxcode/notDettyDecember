import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class ModeFinderTest{

@Test
public void  testToFindTheModeInASetOfNumber(){

int [] numbers = {1,2,1,1,3};
int actualMode = 1;
int expectedMode = ModeFinder.mode(numbers);
assertEquals(expectedMode,expectedMode);
}


}
