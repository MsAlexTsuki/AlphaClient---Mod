package com.alpharip.staffmod.arrowtostartingpoint;
/** Shortest signed turn from player yaw to target bearing. */
public final class ArrowAngleCalculator { public double relativeAngle(double yaw,double bearing){double a=(bearing-yaw)%360.0;if(a>180)a-=360;if(a< -180)a+=360;return a;} }