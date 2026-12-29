package com.alpharip.staffmod.autocommandsonjoin;

import java.util.List; import java.util.Map;
public interface AutoCommandStore {
 List<AutoCommand> list(String normalizedServer); void add(AutoCommand command); void clear(String normalizedServer);
 Map<String,List<AutoCommand>> snapshot();
}