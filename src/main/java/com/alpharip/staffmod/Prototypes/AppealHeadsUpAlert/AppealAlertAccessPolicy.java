package com.alpharip.staffmod.Prototypes.AppealHeadsUpAlert;
/** Authorization boundary. Implementations must consult the approved staff permission source. */
public interface AppealAlertAccessPolicy { boolean canView(String actorId); boolean canManage(String actorId); }
