package caf.war.StudentTaskV2.studenttaskv2relatedtasksview;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.lang3.StringUtils;

public class CurrentStudentTask {
	
	private String taskID;
	private String name;
	private String lastAcceptedBy;
	private String[] assignedTo;
	private Date createdDate;
	private Boolean userCanAccept;
	private String taskType;
	private String workQ;
	private String taskTypeDisplayLabel;
	
	public CurrentStudentTask(String taskID, String name, String lastAcceptedBy, String[] assignedTo, Date createdDate, Boolean userCanAccept, 
			String taskType, String workQ, String taskTypeDisplayLabel) {
		this.taskID = taskID;
		this.name = name;
		this.lastAcceptedBy = lastAcceptedBy;
		this.assignedTo = assignedTo;
		this.createdDate = createdDate;
		this.userCanAccept = userCanAccept;
		this.taskType = taskType;
		this.setWorkQ(workQ);
		this.setTaskTypeDisplayLabel(taskTypeDisplayLabel);
	}
	
	public CurrentStudentTask() {
		this.taskID = StringUtils.EMPTY;
		this.name = StringUtils.EMPTY;
		this.lastAcceptedBy = StringUtils.EMPTY;
		this.assignedTo = null;
		this.createdDate = null;
		this.userCanAccept = null;
		this.taskType = StringUtils.EMPTY;
		this.setWorkQ(StringUtils.EMPTY);
		this.setTaskTypeDisplayLabel(StringUtils.EMPTY);
	}

	
	/**
	 * @return the taskID
	 */
	public String getTaskID() {
		return taskID;
	}
	/**
	 * @param taskID the taskID to set
	 */
	public void setTaskID(String taskID) {
		this.taskID = taskID;
	}
	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}
	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}
	/**
	 * @return the lastAcceptedBy
	 */
	public String getLastAcceptedBy() {
		return lastAcceptedBy;
	}
	/**
	 * @param lastAcceptedBy the lastAcceptedBy to set
	 */
	public void setLastAcceptedBy(String lastAcceptedBy) {
		this.lastAcceptedBy = lastAcceptedBy;
	}

	/**
	 * @return the assignedTo
	 */
	public String[] getAssignedTo() {
		return assignedTo;
	}

	/**
	 * @param assignedTo the assignedTo to set
	 */
	public void setAssignedTo(String[] assignedTo) {
		this.assignedTo = assignedTo;
	}

	/**
	 * @return the createdDate
	 */
	public String getCreatedDate() {
		SimpleDateFormat dfor = new SimpleDateFormat("dd/MM/yyyy");
		return dfor.format(createdDate);
	}

	/**
	 * @param createdDate the createdDate to set
	 */
	public void setCreatedDate(Date createdDate) {
		this.createdDate = createdDate;
	}

	/**
	 * @return the userCanAccept
	 */
	public Boolean getUserCanAccept() {
		return userCanAccept;
	}

	/**
	 * @param userCanAccept the userCanAccept to set
	 */
	public void setUserCanAccept(Boolean userCanAccept) {
		this.userCanAccept = userCanAccept;
	}

	/**
	 * @return the taskType
	 */
	public String getTaskType() {
		return taskType;
	}

	/**
	 * @param taskType the taskType to set
	 */
	public void setTaskType(String taskType) {
		this.taskType = taskType;
	}

	/**
	 * @return the taskTypeDisplayLabel
	 */
	public String getTaskTypeDisplayLabel() {
		return taskTypeDisplayLabel;
	}

	/**
	 * @param taskTypeDisplayLabel the taskTypeDisplayLabel to set
	 */
	public void setTaskTypeDisplayLabel(String taskTypeDisplayLabel) {
		this.taskTypeDisplayLabel = taskTypeDisplayLabel;
	}

	/**
	 * @return the workQ
	 */
	public String getWorkQ() {
		return workQ;
	}

	/**
	 * @param workQ the workQ to set
	 */
	public void setWorkQ(String workQ) {
		this.workQ = workQ;
	}


	
	

}
