package com.alpharip.staffmod.prototypes.anticheatclientside.detectionevidencebuilder;
import java.util.ArrayList; import java.util.List;
/** Validates review input and optional field requirements. */
public final class DetectionEvidenceReviewValidator {
 public DetectionEvidenceReviewValidation validate(List<DetectionEvidenceBuilder.EvidenceItem> items,DetectionEvidenceReviewSettings settings){
  List<String> issues=new ArrayList<String>();
  if(items==null){issues.add("Evidence list is missing.");return new DetectionEvidenceReviewValidation(issues);}
  if(settings==null){issues.add("Review settings are missing.");return new DetectionEvidenceReviewValidation(issues);}
  if(settings.getMaximumItems()<1)issues.add("Maximum item count must be at least 1.");
  else if(items.size()>settings.getMaximumItems())issues.add("Evidence list exceeds configured maximum item count.");
  for(int i=0;i<items.size();i++){DetectionEvidenceBuilder.EvidenceItem item=items.get(i);
   if(item==null){issues.add("Null evidence item at index "+i+".");continue;}
   if(settings.isRequireCategory()&&item.category.trim().isEmpty())issues.add("Empty category at index "+i+".");
   if(settings.isRequireDescription()&&item.description.trim().isEmpty())issues.add("Empty description at index "+i+".");
  }
  return new DetectionEvidenceReviewValidation(issues);
 }
}
