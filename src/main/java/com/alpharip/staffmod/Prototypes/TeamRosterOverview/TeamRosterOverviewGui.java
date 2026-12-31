package com.alpharip.staffmod.Prototypes.TeamRosterOverview;
import net.minecraft.client.gui.*;import org.lwjgl.input.Mouse;import java.io.IOException;import java.util.List;
/** Initial Alpha-styled roster screen. A trusted integration supplies its permission-aware controller. */
public final class TeamRosterOverviewGui extends GuiScreen {
 private static final int ADD=1,BACK=2,REMOVE_BASE=1000,ROW_HEIGHT=24;
 private final GuiScreen parent;private final TeamRosterController controller;
 private GuiTextField idField,nameField,teamField,roleField,searchField;
 private int panelLeft,panelRight,panelTop,panelBottom,listTop,listBottom,visibleRows,scrollOffset,entryFieldWidth,searchFieldWidth;
 private String message="";
 public TeamRosterOverviewGui(GuiScreen parent,TeamRosterController controller){
  if(controller==null)throw new IllegalArgumentException("controller");this.parent=parent;this.controller=controller;
 }
 @Override public void initGui(){
  buttonList.clear();int pw=Math.min(500,Math.max(300,width-20)),ph=Math.min(360,Math.max(250,height-20));
  panelLeft=(width-pw)/2;panelRight=panelLeft+pw;panelTop=(height-ph)/2;panelBottom=panelTop+ph;
  int left=panelLeft+12,available=pw-24,gap=5,fw=(available-3*gap-58)/4,y=panelTop+57;
  entryFieldWidth=fw;searchFieldWidth=available;
  idField=field(20,left,y,fw);nameField=field(21,left+fw+gap,y,fw);teamField=field(22,left+2*(fw+gap),y,fw);roleField=field(23,left+3*(fw+gap),y,fw);
  buttonList.add(new RosterButton(ADD,panelRight-58,y-1,58,20,"ADD"));
  searchField=field(24,left,panelTop+91,available);buttonList.add(new RosterButton(BACK,panelLeft+12,panelBottom-26,58,18,"BACK"));
  listTop=panelTop+126;listBottom=panelBottom-42;visibleRows=Math.max(1,(listBottom-listTop)/ROW_HEIGHT);rebuildRows();
 }
 private GuiTextField field(int id,int x,int y,int w){GuiTextField f=new GuiTextField(id,fontRendererObj,x,y,w,18);f.setMaxStringLength(64);f.setEnableBackgroundDrawing(false);return f;}
 private List<TeamRosterMember> visibleMembers(){return controller.search(new TeamRosterQuery(searchField==null?"":searchField.getText(),"",TeamRosterSort.NAME));}
 private void rebuildRows(){
  for(int i=buttonList.size()-1;i>=0;i--)if(buttonList.get(i).id>=REMOVE_BASE)buttonList.remove(i);
  List<TeamRosterMember> list=visibleMembers();scrollOffset=Math.max(0,Math.min(scrollOffset,Math.max(0,list.size()-visibleRows)));
  for(int row=0;row<Math.min(visibleRows,list.size()-scrollOffset);row++)
   buttonList.add(new RosterButton(REMOVE_BASE+row,panelRight-62,listTop+row*ROW_HEIGHT+2,50,18,"REMOVE"));
 }
 @Override public void updateScreen(){idField.updateCursorCounter();nameField.updateCursorCounter();teamField.updateCursorCounter();roleField.updateCursorCounter();searchField.updateCursorCounter();}
 @Override public void drawScreen(int mx,int my,float partial){
  drawDefaultBackground();drawRect(panelLeft,panelTop,panelRight,panelBottom,0xF00A0C11);drawRect(panelLeft,panelTop,panelRight,panelTop+2,0xFFFFD866);
  drawCenteredString(fontRendererObj,"TEAM ROSTER OVERVIEW",width/2,panelTop+14,0xFFF3F4F6);
  drawCenteredString(fontRendererObj,"STAFF DIRECTORY",width/2,panelTop+30,0xFFFFD866);
  drawString(fontRendererObj,"ID",idField.xPosition,panelTop+46,0xFFB8BDC8);
  drawString(fontRendererObj,"NAME",nameField.xPosition,panelTop+46,0xFFB8BDC8);
  drawString(fontRendererObj,"TEAM",teamField.xPosition,panelTop+46,0xFFB8BDC8);
  drawString(fontRendererObj,"ROLE",roleField.xPosition,panelTop+46,0xFFB8BDC8);
  drawString(fontRendererObj,"SEARCH",searchField.xPosition,panelTop+81,0xFFB8BDC8);
  drawField(idField,entryFieldWidth);drawField(nameField,entryFieldWidth);
  drawField(teamField,entryFieldWidth);drawField(roleField,entryFieldWidth);drawField(searchField,searchFieldWidth);
  drawRect(panelLeft+10,listTop-5,panelRight-10,listBottom,0x6614171E);List<TeamRosterMember> list=visibleMembers();
  TeamRosterStats stats=controller.getSnapshot().getStats();
  drawString(fontRendererObj,stats.getTotalMembers()+" STAFF  |  "+stats.getTeamCount()+" TEAMS",panelLeft+12,panelTop+116,0xFFB8BDC8);
  if(list.isEmpty())drawCenteredString(fontRendererObj,"No matching staff members",width/2,listTop+20,0xFFB8BDC8);
  else for(int row=0;row<Math.min(visibleRows,list.size()-scrollOffset);row++){
   TeamRosterMember m=list.get(scrollOffset+row);int y=listTop+row*ROW_HEIGHT;
   drawRect(panelLeft+13,y,panelRight-13,y+ROW_HEIGHT-2,0xAA191D25);
   drawString(fontRendererObj,fit(m.getName(),105),panelLeft+19,y+7,0xFFF3F4F6);
   drawString(fontRendererObj,fit(m.getTeam(),85),panelLeft+130,y+7,0xFFFFD866);
   drawString(fontRendererObj,fit(m.getRole(),95),panelLeft+220,y+7,0xFFB8BDC8);
   drawString(fontRendererObj,fit(m.getId(),75),panelRight-125,y+7,0xFF858D9B);
  }
  drawString(fontRendererObj,fit(message,panelRight-panelLeft-90),panelLeft+82,panelBottom-25,0xFFB8BDC8);
  super.drawScreen(mx,my,partial);
 }
 private void drawField(GuiTextField f,int fieldWidth){int x=f.xPosition,y=f.yPosition;drawRect(x-1,y-1,x+fieldWidth+1,y+19,f.isFocused()?0xFFFFD866:0xFF454B56);drawRect(x,y,x+fieldWidth,y+18,0xFF11141B);f.drawTextBox();}
 private String fit(String s,int w){return fontRendererObj.trimStringToWidth(s,Math.max(0,w));}
 private void addMember(){
  try{controller.addOrUpdate(new TeamRosterMember(idField.getText(),nameField.getText(),teamField.getText(),roleField.getText()));
   idField.setText("");nameField.setText("");teamField.setText("");roleField.setText("");message="Roster entry saved";rebuildRows();
  }catch(IllegalArgumentException|SecurityException ex){message=ex.getMessage();}
 }
 @Override protected void actionPerformed(GuiButton b)throws IOException{
  if(b.id==BACK){mc.displayGuiScreen(parent);return;}if(b.id==ADD){addMember();return;}
  if(b.id>=REMOVE_BASE){int index=scrollOffset+b.id-REMOVE_BASE;List<TeamRosterMember> list=visibleMembers();
   if(index>=0&&index<list.size())try{controller.remove(list.get(index).getId());message="Roster entry removed";rebuildRows();}catch(SecurityException ex){message=ex.getMessage();}}
 }
 @Override protected void mouseClicked(int x,int y,int button)throws IOException{
  idField.mouseClicked(x,y,button);nameField.mouseClicked(x,y,button);teamField.mouseClicked(x,y,button);roleField.mouseClicked(x,y,button);searchField.mouseClicked(x,y,button);super.mouseClicked(x,y,button);rebuildRows();
 }
 @Override protected void keyTyped(char c,int key)throws IOException{
  if(key==1){mc.displayGuiScreen(parent);return;}idField.textboxKeyTyped(c,key);nameField.textboxKeyTyped(c,key);teamField.textboxKeyTyped(c,key);roleField.textboxKeyTyped(c,key);searchField.textboxKeyTyped(c,key);
  if(key==28&&(idField.isFocused()||nameField.isFocused()||teamField.isFocused()||roleField.isFocused()))addMember();rebuildRows();super.keyTyped(c,key);
 }
 @Override public void handleMouseInput()throws IOException{
  super.handleMouseInput();int wheel=Mouse.getEventDWheel();if(wheel==0)return;
  scrollOffset=Math.max(0,Math.min(Math.max(0,visibleMembers().size()-visibleRows),scrollOffset+(wheel>0?-1:1)));rebuildRows();
 }
 @Override public boolean doesGuiPauseGame(){return false;}
 private static final class RosterButton extends GuiButton{
  RosterButton(int id,int x,int y,int w,int h,String text){super(id,x,y,w,h,text);}
  @Override public void drawButton(net.minecraft.client.Minecraft mc,int mx,int my){
   if(!visible)return;hovered=mx>=xPosition&&my>=yPosition&&mx<xPosition+width&&my<yPosition+height;
   drawRect(xPosition,yPosition,xPosition+width,yPosition+height,hovered?0xFF292D36:0xFF171A21);
   drawRect(xPosition,yPosition,xPosition+width,yPosition+1,hovered?0xFFFFD866:0x664B515D);
   drawCenteredString(mc.fontRendererObj,displayString,xPosition+width/2,yPosition+(height-8)/2,hovered?0xFFFFD866:0xFFE6E8ED);
  }
 }
}
