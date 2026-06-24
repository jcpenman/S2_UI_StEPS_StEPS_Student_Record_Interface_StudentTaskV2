/**
 * 
 */
package caf.war.StudentTaskV2.studenttaskv2view;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;

import caf.war.StudentTaskV2.is.document.StEPS_Common_documents_StudentApplication_Task_Data;

import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * @author BSU-User
 *
 */
@ManagedBean(name = "TaskAttributes")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class TaskAttributes extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {
	
	private java.lang.String taskType;
	private java.lang.String taskFamily;
	private java.lang.Boolean isApplicationTask;
	private java.lang.Boolean isCorrespondenceTask;
	private java.lang.Boolean isNMSBTask;
	private java.lang.Boolean isDSATask;
	private java.lang.Boolean isMSLTask;
	private java.lang.Boolean isAdHocTask;
	private java.lang.Boolean isAdHocReworkTask;
	private java.lang.Boolean isQATask;
	private java.lang.Boolean isMyQaId;
	private java.lang.Boolean isInQA;
	private java.lang.Boolean isReassignableToUser;
	private java.lang.Boolean isReleasableAndPendable;
	private java.lang.Boolean isAssignedToNonCaseworkRole;
	private transient com.webmethods.caf.faces.data.task.TaskDisplayProvider taskDisplayProvider = null;
	private static final String[][] TASKDISPLAYPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{taskDisplayProvider.taskInfo}", "#{row.taskInfo}"},
	};
	private transient caf.war.StudentTaskV2.studenttaskv2view.StudentTaskHelper studentTaskHelper = null;
	private static final String[][] STUDENTTASKHELPER_PROPERTY_BINDINGS = new String[][] {
	};
	/**
     * Override this method to release any resources associated with this session.
     * Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
		this.setTaskType("");
		this.setTaskFamily("");
		this.setIsApplicationTask(false);
		this.setIsCorrespondenceTask(false);
		this.setIsNMSBTask(false);
		this.setIsDSATask(false);
		this.setIsAdHocTask(false);
		this.setIsAdHocReworkTask(false);
		this.setIsQATask(false);
		this.setIsMyQaId(false);
		this.setIsInQA(false);
		this.setIsReassignableToUser(false);
		this.setIsReleasableAndPendable(false);
		this.setIsAssignedToNonCaseworkRole(false);
    
    };
    
	public java.lang.String getTaskType()  {
		
		return taskType;
	}

	public void setTaskType(java.lang.String taskType)  {
		this.taskType = taskType;
	}

	public java.lang.String getTaskFamily()  {
		
		return taskFamily;
	}

	public void setTaskFamily(java.lang.String taskFamily)  {
		this.taskFamily = taskFamily;
	}

	public java.lang.Boolean getIsApplicationTask()  {
		
		return isApplicationTask;
	}

	public void setIsApplicationTask(java.lang.Boolean isApplicationTask)  {
		this.isApplicationTask = isApplicationTask;
	}

	public java.lang.Boolean getIsCorrespondenceTask()  {
		
		return isCorrespondenceTask;
	}

	public void setIsCorrespondenceTask(java.lang.Boolean isCorrespondenceTask)  {
		this.isCorrespondenceTask = isCorrespondenceTask;
	}

	public java.lang.Boolean getIsNMSBTask()  {
		
		return isNMSBTask;
	}

	public void setIsNMSBTask(java.lang.Boolean isNMSBTask)  {
		this.isNMSBTask = isNMSBTask;
	}

	public java.lang.Boolean getIsDSATask()  {
		
		return isDSATask;
	}


	public java.lang.Boolean getIsMSLTask()  {
		
		return isMSLTask;
	}
	
	public void setIsDSATask(java.lang.Boolean isDSATask)  {
		this.isDSATask = isDSATask;
	}

	public void setIsMSLTask(java.lang.Boolean isMSLTask)  {
		this.isMSLTask = isMSLTask;
	}
	
	public java.lang.Boolean getIsAdHocTask()  {
		
		return isAdHocTask;
	}

	public void setIsAdHocTask(java.lang.Boolean isAdHocTask)  {
		this.isAdHocTask = isAdHocTask;
	}

	public java.lang.Boolean getIsAdHocReworkTask()  {
		
		return isAdHocReworkTask;
	}

	public void setIsAdHocReworkTask(java.lang.Boolean isAdHocReworkTask)  {
		this.isAdHocReworkTask = isAdHocReworkTask;
	}

	public java.lang.Boolean getIsQATask()  {
		return isQATask;
	}

	public void setIsQATask(java.lang.Boolean isQATask)  {
		this.isQATask = isQATask;
	}

	public java.lang.Boolean getIsInQA()  {
		
		return isInQA;
	}

	public void setIsInQA(java.lang.Boolean isInQA)  {
		this.isInQA = isInQA;
	}

	public java.lang.Boolean getIsMyQaId()  {
		
		return isMyQaId;
	}

	public void setIsMyQaId(java.lang.Boolean isMyQaId)  {
		this.isMyQaId = isMyQaId;
	}

	public java.lang.Boolean getIsReassignableToUser()  {
		
		return isReassignableToUser;
	}

	public void setIsReassignableToUser(java.lang.Boolean isReassignableToUser)  {
		this.isReassignableToUser = isReassignableToUser;
	}

	public java.lang.Boolean getIsReleasableAndPendable()  {
		
		return isReleasableAndPendable;
	}

	public void setIsReleasableAndPendable(java.lang.Boolean isReleasableAndPendable)  {
		this.isReleasableAndPendable = isReleasableAndPendable;
	}

	public java.lang.Boolean getIsAssignedToNonCaseworkRole()  {
		
		return isAssignedToNonCaseworkRole;
	}

	public void setIsAssignedToNonCaseworkRole(java.lang.Boolean isAssignedToNonCaseworkRole)  {
		this.isAssignedToNonCaseworkRole = isAssignedToNonCaseworkRole;
	}
	
	/**
	 * This method calls various methods to update the task data from its type and current status
	 * @param studentTaskData
	 * @param assignedTo
	 */
	protected void update(StEPS_Common_documents_StudentApplication_Task_Data studentTaskData, String[] assignedTo) {
		this.setTaskType(studentTaskData.getTaskType());
		this.resolveTaskTypeFlags();
		this.resolveQAFlags(studentTaskData);
		this.resolveControlFlags(studentTaskData, assignedTo);
	}

	/**
	 * This method updates the tasks task type flags depending on its task data and current status and attributes
	 */
	private void resolveTaskTypeFlags() {
		if(this.getTaskType()!=null&&this.getTaskType().indexOf("APPLICATION")>-1) {
			this.setIsApplicationTask(true);
			this.setIsCorrespondenceTask(false);
	    } else if(this.getTaskType()!=null&&this.getTaskType().indexOf("CORRESPONDENCE")>-1) {
	    	this.setIsApplicationTask(false);
	    	this.setIsCorrespondenceTask(true);
	    } else {
	    	this.setIsApplicationTask(false);
	    	this.setIsCorrespondenceTask(false);
	    }
		if(this.getTaskType()!=null&&this.getTaskType().indexOf("NMSB")>-1) {
			this.setIsNMSBTask(true);
			this.setIsDSATask(false);
	    	this.setIsMSLTask(false);
	    } else if(this.getTaskType()!=null&&this.getTaskType().indexOf("DSA")>-1) {
	    	this.setIsNMSBTask(false);
	    	this.setIsDSATask(true);
	    	this.setIsMSLTask(false);
	    } else if(this.getTaskType()!=null&&this.getTaskType().indexOf("LOAN")>-1) {
	    	this.setIsNMSBTask(false);
	    	this.setIsDSATask(false);
	    	this.setIsMSLTask(true);
	    } else {
	    	this.setIsNMSBTask(false);
	    	this.setIsDSATask(false);
	    	this.setIsMSLTask(false);
	    }
		if(this.getTaskType()!=null&&this.getTaskType().indexOf("ADHOC")>-1) {
			this.setIsAdHocTask(true);
	    	if(this.getTaskType().indexOf("REWORK")!=-1) {
				this.setIsAdHocReworkTask(true);
		    } else {
		    	this.setIsAdHocReworkTask(false);
		    }
	    } else {
	    	this.setIsAdHocTask(false);
	    	this.setIsAdHocReworkTask(false);
	    }
	}

	/**
	 * This method determines the QA flags from its task data
	 * @param studentTaskData
	 */
	private void resolveQAFlags(StEPS_Common_documents_StudentApplication_Task_Data studentTaskData) {
		if(this.getTaskType()!=null&&this.getTaskType().indexOf("QA")!=-1&&this.getTaskType().indexOf("REWORK")==-1) {
	    	this.setTaskFamily("QA");
	    	this.setIsQATask(true);
	    	this.setIsMyQaId(studentTaskData.getUserID().equalsIgnoreCase(this.getFacesContext().getExternalContext().getUserPrincipal().getName()));
	    } else {
	    	this.setTaskFamily("CASEWORK");
	    	this.setIsQATask(false);
	    	this.setIsMyQaId(false);
	    }
		
		if((studentTaskData.getReturnCaseWork()!=null&&studentTaskData.getReturnCaseWork().equalsIgnoreCase("true"))||(this.getIsQATask()!=null && this.getIsQATask())) {
	    	this.setIsInQA(true);
	    }else{
	    	this.setIsInQA(false);
	    }
	}

	/**
	 * This method updates the Control flags for the task from the task data
	 * @param studentTaskData
	 * @param assignedTo
	 */
	private void resolveControlFlags(StEPS_Common_documents_StudentApplication_Task_Data studentTaskData, String[] assignedTo) {
		
		if(studentTaskData.getIsAssignedToNonCaseworkRole()!=null&&studentTaskData.getIsAssignedToNonCaseworkRole().equalsIgnoreCase("true")) {
			this.setIsAssignedToNonCaseworkRole(true);
		} else {
			this.setIsAssignedToNonCaseworkRole(false);		
		}
		
		if(this.getIsDSATask()&&studentTaskData.getRouteFrom()!=null&&studentTaskData.getRouteFrom().length()>0) {
			this.setIsReassignableToUser(this.getStudentTaskHelper().isNamedUserInRole(studentTaskData.getRouteFrom(), "STEPSDSAWQ"));
	    } else if(this.getIsNMSBTask()&&studentTaskData.getRouteFrom()!=null&&studentTaskData.getRouteFrom().length()>0) {
	    	this.setIsReassignableToUser(this.getStudentTaskHelper().isNamedUserInRole(studentTaskData.getRouteFrom(), "STEPSNMSBWQ"));
	    } else if(studentTaskData.getRouteFrom()!=null&&studentTaskData.getRouteFrom().length()>0) {
	    	this.setIsReassignableToUser(true);
	    } else {
	    	this.setIsReassignableToUser(false);
	    }
		this.setIsReleasableAndPendable(!(this.getStudentTaskHelper().isCurrentUserSuperUser()&&this.getStudentTaskHelper().isAssignedToCurrentUserOnly(assignedTo)));
	}

	public com.webmethods.caf.faces.data.task.TaskDisplayProvider getTaskDisplayProvider()  {
		if (taskDisplayProvider == null) {
		    taskDisplayProvider = (com.webmethods.caf.faces.data.task.TaskDisplayProvider)resolveExpression("#{TaskDisplayProvider}");
		}
	
	    resolveDataBinding(TASKDISPLAYPROVIDER_PROPERTY_BINDINGS, taskDisplayProvider, "taskDisplayProvider", false, false);
		return taskDisplayProvider;
	}

	public caf.war.StudentTaskV2.studenttaskv2view.StudentTaskHelper getStudentTaskHelper()  {
		if (studentTaskHelper == null) {
		    studentTaskHelper = (caf.war.StudentTaskV2.studenttaskv2view.StudentTaskHelper)resolveExpression("#{StudentTaskHelper}");
		}
	
	    resolveDataBinding(STUDENTTASKHELPER_PROPERTY_BINDINGS, studentTaskHelper, "studentTaskHelper", false, false);
		return studentTaskHelper;
	}


}