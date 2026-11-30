import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class GradeConverterTest {
 private GradeConverter converter;
    private int score;

    @Before
    public void setUp() throws Exception {
        converter = new GradeConverter();
    }

    @Test
    public void testconvert1() {
        String expected = "A";
        String actual = converter.convert (100 );
        assertEquals(expected, actual);
    }
    @Test
    public void testconvert2() {
        String expected = "A";
        String actual = converter.convert(90 );
        assertEquals(expected, actual);
    }
    @Test
    public void testconvert3() {
        String expected = "B";
        String actual = converter.convert (89 );
        assertEquals(expected, actual);
    }  @Test
    public void testconvert4() {
        String expected = "B";
        String actual = converter.convert (80);
        assertEquals(expected, actual);
    }  @Test
    public void testconvert5() {
        String expected = "C";
        String actual = converter.convert (79 );
        assertEquals(expected, actual);
    }  @Test
    public void testconvert6() {
        String expected = "C";
        String actual = converter.convert (70 );
        assertEquals(expected, actual);
    }  @Test
    public void testconvert7() {
        String expected = "D";
        String actual = converter.convert (69 );
        assertEquals(expected, actual);
    }  @Test
    public void testconvert8() {
        String expected = "D";
        String actual = converter.convert (60 );
        assertEquals(expected, actual);
    }  @Test
    public void testconvert9() {
        String expected = "E";
        String actual = converter.convert (59);
        assertEquals(expected, actual);
    }  @Test
    public void testconvert10() {
        String expected = "E";
        String actual = converter.convert (0 );
        assertEquals(expected, actual);
    }

}