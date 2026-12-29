package com.alpharip.staffmod.autocommandsonjoin;

import java.util.Collections;
public final class JoinCommandPlanner {
 private final AutoCommandService service;private final ServerIdentityNormalizer normalizer=new ServerIdentityNormalizer();
 public JoinCommandPlanner(AutoCommandService s){if(s==null)throw new IllegalArgumentException("service");service=s;}
 public JoinCommandPlan plan(JoinContext c,boolean enabled){if(c==null)throw new IllegalArgumentException("context");return new JoinCommandPlan(normalizer.normalize(c.getServer()),enabled?service.getCommands(c.getServer()):Collections.<String>emptyList());}
}