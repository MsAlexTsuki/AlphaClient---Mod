package com.alpharip.staffmod.Prototypes.AlphaServerCore.registry;
import com.alpharip.staffmod.Prototypes.AlphaServerCore.model.ServerRecord;import java.util.List;
public interface ServerRepository {void save(List<ServerRecord> servers);List<ServerRecord> load();}
