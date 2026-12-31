package com.alpharip.staffmod.Prototypes.backup.BackupRestoreTest;
public final class BackupRestoreTest {
 public static final String FEATURE_NAME="Backup Restore Test", CATEGORY="Security", STATUS="PROTOTYPE";
 private final BackupArchiveValidator validator; private final BackupRestoreExecutor executor;
 public BackupRestoreTest(){this(BackupTestSettings.defaults(),new InMemoryBackupRestoreTarget());}
 public BackupRestoreTest(BackupTestSettings s,BackupRestoreTarget t){validator=new BackupArchiveValidator(s);executor=new BackupRestoreExecutor(t,s);}
 public Result inspect(String payload){BackupTestReport r=validator.inspect(payload);return new Result(r.isPassed(),r.toSummary());}
 public BackupTestReport inspectArchive(String payload){return validator.inspect(payload);}
 public BackupTestReport testRestore(String payload){return executor.test(payload);}
 public static final class Result {public final boolean passed;public final String message;private Result(boolean p,String m){passed=p;message=m;}}
}