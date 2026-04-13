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
        String[] subjectVariants = {"math", "science"};
        return containsAnyVariant( statement, subjectVariants );

    }
    
    private boolean isSchoolRelated(String statement) {
        String[] schoolVariants = {"KHS", "Kents Hill"};
        return containsAnyVariant( statement, schoolVariants );
    }
    
    private boolean isSportRelated(String statement) { 
        String[] sportVariants = {"baseball", "basketball", "football", "soccer", "track", "equestrian", "lacrosse", "hockey", "golf", "tennis", "ski", "snowboard"};
        return containsAnyVariant( statement, sportVariants );
    }
        
    private boolean containsAnyVariant(String string, String[] variants) {
        for( String s : variants ) {
            if( findPhrase(string, s, 0) != -1 ) {
                return true;
            }
        }   
        return false;        
    }
    
    private int findPhrase(String statement, String goal, int startPos)
    {
       String phrase = statement.toLowerCase(); 
       goal = goal.toLowerCase();
       int position = phrase.indexOf(goal, startPos);
       while (position >= 0)
       {
          String before = " ", after = " "; 
          if (position > 0)
          {
             before = phrase.substring(position - 1, position);
          }
          if (position + goal.length() < phrase.length())
          {
             after = phrase.substring(position + goal.length(),
    position + goal.length() + 1);
          }
    
    /* determine the values of index, before, and after at this point in the method. */
          if (((before.compareTo("a") < 0) || (before.compareTo("z") > 0)) && 
             ((after.compareTo("a") < 0) || (after.compareTo("z") > 0)))
          {
              return position;
          }
          position = phrase.indexOf(goal, position + 1);
       }
       return -1;
    }    
}