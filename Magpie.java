public class Magpie
{
    private enum StatementType {
        I_WANT, WOULD_LIKE, SUBJECT, SCHOOL, SPORT, UNKNOWN;
    }

    /**
     * Take a statement with "I want ." and transform it 
     * into "I would like , too!"
     * @param statement the user statement, assumed to contain 
     *            "I want"
     * @return the transformed statement
     */
    private String transformIWantStatement(String statement)
    {
        // Your code for Activity 3 Part b goes here
        int subjectIndex = findPhrase(statement, "I want", 0) + 7; // 7 = length of "I want "
        String subject = statement.substring(subjectIndex); 
        return "I would like "  + subject + ",too!"; // Modify this statement to return the correct String
    }

    /**
     * Take a statement with "Would you like to  with me?" 
     * and transform it into 
     * "When would you like me to  with you?"
     * @param statement the user statement, assumed to contain "Would 
     *            you like to" and "with me"
     * @return the transformed statement
     */
    private String transformWouldYouLikeStatement(String statement)
    {
        // Your code for Activity 3 Part c goes here
        int subjectIndex = findPhrase(statement, "Would you like", 0) + 15; // 15 = length of "Would you like "
        int endOfSubjectIndex = findPhrase(statement, " with me", subjectIndex);
        String subject = statement.substring(subjectIndex,endOfSubjectIndex);
        return "When would you like me to " + subject + " with you?”"; // Modify this statement to return the correct String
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
            case I_WANT: return transformIWantStatement(statement);
            case WOULD_LIKE: return transformWouldYouLikeStatement(statement);
            case UNKNOWN: return getRandomResponse();
            default: return getRandomResponse();
        }
    }

    private StatementType categorizeStatement(String statement) {
        if( isSubjectRelated( statement ) ) { return StatementType.SUBJECT; }
        if( isSchoolRelated( statement ) ) { return StatementType.SCHOOL; }
        if( isSportRelated( statement ) ) { return StatementType.SPORT; }
        if( isIWantStatement( statement ) ) { return StatementType.I_WANT; }
        if( isWouldLikeStatement( statement ) ) { return StatementType.WOULD_LIKE; }
        return StatementType.UNKNOWN;
    }

    private boolean isIWantStatement(String statement) {
        return findPhrase(statement, "I want", 0) >= 0;
    }

    private boolean isWouldLikeStatement(String statement) {
        return findPhrase(statement, "Would you like", 0) >= 0;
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