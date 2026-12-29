package com.alpharip.staffmod.askmentorbutton;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Compatibility facade for creating and listing local mentor requests. */
public final class AskMentorButton {
    public static final String NAME = "Ask Mentor Button";
    public static final String CATEGORY = "TrialModerator";
    public static final String STATUS = "NEW";
    public static final String REQUIRED_ACCESS = "Unconfirmed";

    public static final class Request {
        public final String id;
        public final String author;
        public final String question;
        public final long createdAt;
        private Request(String id, String author, String question, long createdAt) {
            this.id = id; this.author = author; this.question = question; this.createdAt = createdAt;
        }
    }

    private final MentorRequestService service = new MentorRequestService();
    public synchronized Request create(String id, String author, String question) {
        MentorRequest created = service.create(id, author, question);
        return new Request(created.getId(), created.getAuthor(), created.getQuestion(), created.getCreatedAt());
    }
    public synchronized List<Request> snapshot() {
        List<Request> result = new ArrayList<Request>();
        for (MentorRequest request : service.snapshot()) {
            result.add(new Request(request.getId(), request.getAuthor(), request.getQuestion(), request.getCreatedAt()));
        }
        return Collections.unmodifiableList(result);
    }
}