package com.alpharip.staffmod.staffops.ideas;
import java.util.*;
public final class LadderMovementValidation {private final List<String> messages;public LadderMovementValidation(List<String> m){messages=Collections.unmodifiableList(new ArrayList<String>(m));}public boolean isValid(){return messages.isEmpty();}public List<String> getMessages(){return messages;}}