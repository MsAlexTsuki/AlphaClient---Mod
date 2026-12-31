package com.alpharip.staffmod.detectioncenter.ruleeditor;
/** Feature-specific domain algorithms for DetectionRuleEditor: basic expression structure validation. */
public final class RuleEditorEngine {
 public boolean isValidExpression(String expression){
 if(expression==null||expression.trim().isEmpty())return false;String s=expression.trim();String[] operators={">=","<=","==","!=",">","<"};
 for(String op:operators){int i=s.indexOf(op);if(i>0&&i+op.length()<s.length())return true;}return false;
}
}