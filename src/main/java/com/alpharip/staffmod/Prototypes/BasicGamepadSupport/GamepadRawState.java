package com.alpharip.staffmod.Prototypes.BasicGamepadSupport;

import java.util.ArrayList; import java.util.Collections; import java.util.List;
/** Immutable raw state frame; button indexes and axis indexes are backend-defined. */
public final class GamepadRawState {
 private final String deviceId; private final boolean[] buttons; private final double[] axes; private final long timestamp;
 public GamepadRawState(String deviceId,boolean[] buttons,double[] axes,long timestamp){
  this.deviceId=deviceId;this.buttons=buttons==null?new boolean[0]:buttons.clone();this.axes=axes==null?new double[0]:axes.clone();this.timestamp=timestamp;
 }
 public String getDeviceId(){return deviceId;} public int getButtonCount(){return buttons.length;} public int getAxisCount(){return axes.length;}
 public boolean isButtonPressed(int index){return index>=0&&index<buttons.length&&buttons[index];}
 public double getAxis(int index){return index>=0&&index<axes.length?axes[index]:Double.NaN;}
 public long getTimestamp(){return timestamp;}
 public List<Boolean> buttonSnapshot(){List<Boolean> out=new ArrayList<Boolean>();for(boolean b:buttons)out.add(b);return Collections.unmodifiableList(out);}
 public List<Double> axisSnapshot(){List<Double> out=new ArrayList<Double>();for(double a:axes)out.add(a);return Collections.unmodifiableList(out);}
}
