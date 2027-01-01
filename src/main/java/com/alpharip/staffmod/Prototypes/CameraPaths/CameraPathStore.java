package com.alpharip.staffmod.Prototypes.CameraPaths;

import java.util.List;
public interface CameraPathStore { void save(CameraPath path);CameraPath find(String id);List<CameraPath> list();boolean delete(String id); }