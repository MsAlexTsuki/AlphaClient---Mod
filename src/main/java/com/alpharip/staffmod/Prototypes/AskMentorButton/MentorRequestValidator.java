package com.alpharip.staffmod.askmentorbutton;
public final class MentorRequestValidator {
    public void validate(String id,String author,String question) {
        required(id,"id"); required(author,"author"); required(question,"question");
        if(id.trim().length()>80) throw new IllegalArgumentException("id exceeds 80 characters");
        if(author.trim().length()>64) throw new IllegalArgumentException("author exceeds 64 characters");
        if(question.trim().length()>2000) throw new IllegalArgumentException("question exceeds 2000 characters");
    }
    public void validateMentor(String mentorId){required(mentorId,"mentorId");if(mentorId.trim().length()>64)throw new IllegalArgumentException("mentorId exceeds 64 characters");}
    public void validateResponse(String response){required(response,"response");if(response.trim().length()>4000)throw new IllegalArgumentException("response exceeds 4000 characters");}
    private void required(String value,String field){if(value==null||value.trim().isEmpty())throw new IllegalArgumentException(field+" is required");}
}