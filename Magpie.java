public class Magpie
{
    /**
     * Pick a default response to use if nothing else fits.
     * @return a non-committal string
     */
    private String getRandomResponse()        
    {
        final String[] noncommitalResponses = {"Interesting.","Okay.","I haven't heard that before.","What else could you tell me about that?","Oh really?","Tell me more."};
        final int NUMBER_OF_RESPONSES = noncommitalResponses.length;
        int whichResponse = randomNonNegativeInt(NUMBER_OF_RESPONSES); 
        
        return noncommitalResponses[whichResponse];
    }
    
    private int randomNonNegativeInt() {
        return randomNonNegativeInt( Integer.MAX_VALUE ); 
    }
    
    private int randomNonNegativeInt( int max ) {
        return randomIntInRange( 0, max );
    }
    
    private int randomIntInRange( int min, int max ) {
        if( min > max ) { throw new IllegalArgumentException( "min value cannot exceed max value: " + min + " > " + max); }
        int spread = max - min;
        int r = (int) (Math.random() * spread);
        return min + r;
    }

     /**
     * Get a default greeting     
     * @return a greeting
     */
    public String getGreeting()
    {
        return "Hello, let's talk. Type in \"Bye\" to end our chat.";
    }

    /**
     * Gives a response to a user statement
     * 
     * @param statement the user statement
     * @return a response based on the rules given
     */
    public String getResponse(String statement)
    {
        String response = "";        
        response = getRandomResponse();       
        return response;
    }
}