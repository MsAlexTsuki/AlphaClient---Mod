package com.alpharip.staffmod.arrowtostartingpoint;
/** Bearing convention: 0 degrees is positive Z; 90 degrees is positive X. */
public final class ArrowBearingCalculator { public double calculate(double x1,double z1,double x2,double z2){return normalize(Math.toDegrees(Math.atan2(x2-x1,z2-z1)));} public double normalize(double a){double n=a%360.0;return n<0?n+360.0:n;} }