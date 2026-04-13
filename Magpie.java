public class Magpie
{
    private enum StatementType {
        SUBJECT, SCHOOL, SPORT, UNKNOWN;
    }
    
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
        StatementType type = categorizeStatement(statement);
        switch( type ) {
            case SUBJECT: return "Is that your favorite class?";
            case SCHOOL: return "Kents Hill is the best!";
            case SPORT: return "That's a cool sport!";
            case UNKNOWN: return getRandomResponse();
            default: return getRandomResponse();
        }
    }
    
    private StatementType categorizeStatement(String statement) {
        if( isSubjectRelated( statement ) ) { return StatementType.SUBJECT; }
        if( isSchoolRelated( statement ) ) { return StatementType.SCHOOL; }
        if( isSportRelated( statement ) ) { return StatementType.SPORT; }
        return StatementType.UNKNOWN;
    }
    
    private boolean isSubjectRelated(String statement) {
        String[] subjectVariants = {"Math ", "math ", " math ", " Math ", " math,", " Math,", " math.", " Math.", "Science ", "science ", " science ", " Science ", " science,", " Science,", " science.", " Sceince."};
        return containsAnyVariant( statement, subjectVariants );

    }
    
    private boolean isSchoolRelated(String statement) {
        String[] schoolVariants = {"KHS", "Kents Hill"};
        return containsAnyVariant( statement, schoolVariants );
    }
    
    private boolean isSportRelated(String statement) { 
        String[] sportVariants = {"baseball", "Baseball", "basketball", "Basketball", "football", "Football", "Soccer", "soccer", "track", "Track", "equestrian", "Equestrian", "Lacrosse", "lacrosse", "hockey", "Hockey", "golf", "Golf", "tennis", "Tennis", "ski", "Ski", "Snowboard", "snowboard"};
        return containsAnyVariant( statement, sportVariants );
    }
    
    
    
    private boolean containsAnyVariant(String string, String[] variants) {
        for( String s : variants ) {
            if( string.indexOf(s) != -1 ) {
                return true;
            }
        }   
        return false;        
    }    
}