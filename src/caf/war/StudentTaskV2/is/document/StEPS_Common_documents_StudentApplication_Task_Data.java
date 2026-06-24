package caf.war.StudentTaskV2.is.document;

 import java.io.Serializable;

/**
 * IS document wrapper
 */
public  class StEPS_Common_documents_StudentApplication_Task_Data extends java.lang.Object implements Serializable {

	
	private static final long serialVersionUID = 1L;
	// IS Document type used to generate this class
	public static final String DOCUMENT_TYPE = "StEPS_Common.documents.StudentApplication:Task_Data";

	// Used by Designer to access the source document.
	 @SuppressWarnings("unused")
	private static final String DOCUMENT_SRC = "http://172.26.33.73:5555";
	private java.lang.String[] displayMsg = null;
	private java.lang.String dateDue;
	private java.lang.String sortableDateDue;
	private java.lang.String dateReceived;
	private java.lang.String sortableDateReceived;
	private java.lang.String taskType;
	private java.lang.String status;
	private java.lang.String workQueue;
	private java.lang.String qaID;
	private java.lang.String routeBackUserName;
	private java.lang.String routeFrom;
	private java.lang.String routeTo;
	private java.lang.String routingReasonCustom;
	private java.lang.String userID;
	private java.lang.String routingReasonStandard;
	private java.lang.String referenceID;
	private java.lang.String taskTypeDisplayLabel;
	private java.lang.String previousUserID;
	private java.lang.String previousQAID;
	private java.lang.String returnCaseWork;
	private java.lang.String adHocTaskQARoleName;
	private java.lang.String category;
	private java.lang.String categoryDisplayLabel;
	private java.lang.String batchTypeCode;
	private java.lang.String documentTypeCode;
	private java.lang.String qaFailRecorded;
	private java.lang.String isAssignedToNonCaseworkRole;
	public static String[][] FIELD_NAMES = new String[][] {{"displayMsg", "displayMsg"},{"dateDue", "dateDue"},{"sortableDateDue", "sortableDateDue"},{"dateReceived", "dateReceived"},{"sortableDateReceived", "sortableDateReceived"},{"taskType", "taskType"},{"status", "status"},{"workQueue", "workQueue"},{"qaID", "qaID"},{"routeBackUserName", "routeBackUserName"},{"routeFrom", "routeFrom"},{"routeTo", "routeTo"},{"routingReasonCustom", "RoutingReasonCustom"},{"userID", "userID"},{"routingReasonStandard", "routingReasonStandard"},{"referenceID", "referenceID"},{"taskTypeDisplayLabel", "taskTypeDisplayLabel"},{"previousUserID", "previousUserID"},{"previousQAID", "previousQAID"},{"returnCaseWork", "returnCaseWork"},{"adHocTaskQARoleName", "adHocTaskQARoleName"},{"category", "category"},{"categoryDisplayLabel", "categoryDisplayLabel"},{"batchTypeCode", "batchTypeCode"},{"documentTypeCode", "documentTypeCode"},{"qaFailRecorded", "qaFailRecorded"},{"isAssignedToNonCaseworkRole", "isAssignedToNonCaseworkRole"},{"taskWorkFlowHistory", "taskWorkFlowHistory"},
	};
	private caf.war.StudentTaskV2.is.document.STEPS_UI_Student_Task_Docs_TaskWorkFlowHistory[] taskWorkFlowHistory = null;
 
	
	public StEPS_Common_documents_StudentApplication_Task_Data() {
	}


	public java.lang.String[] getDisplayMsg()  {
		if (displayMsg == null) {
			//TODO: create/set default value here
		}
		return displayMsg;
	}


	public void setDisplayMsg(java.lang.String[] displayMsg)  {
		this.displayMsg = displayMsg;
	}


	public java.lang.String getDateDue()  {
		
		return dateDue;
	}


	public void setDateDue(java.lang.String dateDue)  {
		this.dateDue = dateDue;
	}


	public java.lang.String getSortableDateDue()  {
		
		return sortableDateDue;
	}


	public void setSortableDateDue(java.lang.String sortableDateDue)  {
		this.sortableDateDue = sortableDateDue;
	}


	public java.lang.String getDateReceived()  {
		
		return dateReceived;
	}


	public void setDateReceived(java.lang.String dateReceived)  {
		this.dateReceived = dateReceived;
	}


	public java.lang.String getSortableDateReceived()  {
		
		return sortableDateReceived;
	}


	public void setSortableDateReceived(java.lang.String sortableDateReceived)  {
		this.sortableDateReceived = sortableDateReceived;
	}


	public java.lang.String getTaskType()  {
		
		return taskType;
	}


	public void setTaskType(java.lang.String taskType)  {
		this.taskType = taskType;
	}


	public java.lang.String getStatus()  {
		
		return status;
	}


	public void setStatus(java.lang.String status)  {
		this.status = status;
	}


	public java.lang.String getWorkQueue()  {
		
		return workQueue;
	}


	public void setWorkQueue(java.lang.String workQueue)  {
		this.workQueue = workQueue;
	}


	public java.lang.String getQaID()  {
		
		return qaID;
	}


	public void setQaID(java.lang.String qaID)  {
		this.qaID = qaID;
	}


	public java.lang.String getRouteBackUserName()  {
		
		return routeBackUserName;
	}


	public void setRouteBackUserName(java.lang.String routeBackUserName)  {
		this.routeBackUserName = routeBackUserName;
	}


	public java.lang.String getRouteFrom()  {
		
		return routeFrom;
	}


	public void setRouteFrom(java.lang.String routeFrom)  {
		this.routeFrom = routeFrom;
	}


	public java.lang.String getRouteTo()  {
		
		return routeTo;
	}


	public void setRouteTo(java.lang.String routeTo)  {
		this.routeTo = routeTo;
	}


	public java.lang.String getRoutingReasonCustom()  {
		
		return routingReasonCustom;
	}


	public void setRoutingReasonCustom(java.lang.String routingReasonCustom)  {
		this.routingReasonCustom = routingReasonCustom;
	}


	public java.lang.String getUserID()  {
		
		return userID;
	}


	public void setUserID(java.lang.String userID)  {
		this.userID = userID;
	}


	public java.lang.String getRoutingReasonStandard()  {
		
		return routingReasonStandard;
	}


	public void setRoutingReasonStandard(java.lang.String routingReasonStandard)  {
		this.routingReasonStandard = routingReasonStandard;
	}


	public java.lang.String getReferenceID()  {
		
		return referenceID;
	}


	public void setReferenceID(java.lang.String referenceID)  {
		this.referenceID = referenceID;
	}


	public java.lang.String getTaskTypeDisplayLabel()  {
		
		return taskTypeDisplayLabel;
	}


	public void setTaskTypeDisplayLabel(java.lang.String taskTypeDisplayLabel)  {
		this.taskTypeDisplayLabel = taskTypeDisplayLabel;
	}


	public java.lang.String getPreviousUserID()  {
		
		return previousUserID;
	}


	public void setPreviousUserID(java.lang.String previousUserID)  {
		this.previousUserID = previousUserID;
	}


	public java.lang.String getPreviousQAID()  {
		
		return previousQAID;
	}


	public void setPreviousQAID(java.lang.String previousQAID)  {
		this.previousQAID = previousQAID;
	}


	public java.lang.String getReturnCaseWork()  {
		
		return returnCaseWork;
	}


	public void setReturnCaseWork(java.lang.String returnCaseWork)  {
		this.returnCaseWork = returnCaseWork;
	}


	public java.lang.String getAdHocTaskQARoleName()  {
		
		return adHocTaskQARoleName;
	}


	public void setAdHocTaskQARoleName(java.lang.String adHocTaskQARoleName)  {
		this.adHocTaskQARoleName = adHocTaskQARoleName;
	}


	public java.lang.String getCategory()  {
		
		return category;
	}


	public void setCategory(java.lang.String category)  {
		this.category = category;
	}


	public java.lang.String getCategoryDisplayLabel()  {
		
		return categoryDisplayLabel;
	}


	public void setCategoryDisplayLabel(java.lang.String categoryDisplayLabel)  {
		this.categoryDisplayLabel = categoryDisplayLabel;
	}


	public java.lang.String getBatchTypeCode()  {
		
		return batchTypeCode;
	}


	public void setBatchTypeCode(java.lang.String batchTypeCode)  {
		this.batchTypeCode = batchTypeCode;
	}


	public java.lang.String getDocumentTypeCode()  {
		
		return documentTypeCode;
	}


	public void setDocumentTypeCode(java.lang.String documentTypeCode)  {
		this.documentTypeCode = documentTypeCode;
	}


	public java.lang.String getQaFailRecorded()  {
		
		return qaFailRecorded;
	}


	public void setQaFailRecorded(java.lang.String qaFailRecorded)  {
		this.qaFailRecorded = qaFailRecorded;
	}


	public java.lang.String getIsAssignedToNonCaseworkRole()  {
		
		return isAssignedToNonCaseworkRole;
	}


	public void setIsAssignedToNonCaseworkRole(java.lang.String isAssignedToNonCaseworkRole)  {
		this.isAssignedToNonCaseworkRole = isAssignedToNonCaseworkRole;
	}


	public caf.war.StudentTaskV2.is.document.STEPS_UI_Student_Task_Docs_TaskWorkFlowHistory[] getTaskWorkFlowHistory()  {
		if (taskWorkFlowHistory == null) {
			//TODO: create/set default value here
		}
		return taskWorkFlowHistory;
	}


	public void setTaskWorkFlowHistory(caf.war.StudentTaskV2.is.document.STEPS_UI_Student_Task_Docs_TaskWorkFlowHistory[] taskWorkFlowHistory)  {
		this.taskWorkFlowHistory = taskWorkFlowHistory;
	}
	
	

}