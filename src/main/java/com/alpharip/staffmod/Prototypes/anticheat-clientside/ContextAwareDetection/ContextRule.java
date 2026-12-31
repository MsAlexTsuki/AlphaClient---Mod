package com.alpharip.staffmod.prototypes.anticheatclientside.contextawaredetection;
/** One named condition evaluated against a context attribute. */
public final class ContextRule {
 private final String id,description,key,expectedValue; private final ContextRuleOperator operator;
 public ContextRule(String id,String description,String key,ContextRuleOperator operator,String expectedValue){this.id=id;this.description=description;this.key=key;this.operator=operator;this.expectedValue=expectedValue;}
 public String getId(){return id;} public String getDescription(){return description;} public String getKey(){return key;} public ContextRuleOperator getOperator(){return operator;} public String getExpectedValue(){return expectedValue;}
}
