package com.alpharip.staffmod.alphadetectionlaboratory;

public final class ExperimentRunResult { private final boolean accepted; private final String code,message; private final ExperimentRun run; public ExperimentRunResult(boolean accepted,String code,String message,ExperimentRun run){this.accepted=accepted;this.code=code;this.message=message;this.run=run;} public boolean isAccepted(){return accepted;} public String getCode(){return code;} public String getMessage(){return message;} public ExperimentRun getRun(){return run;} }
