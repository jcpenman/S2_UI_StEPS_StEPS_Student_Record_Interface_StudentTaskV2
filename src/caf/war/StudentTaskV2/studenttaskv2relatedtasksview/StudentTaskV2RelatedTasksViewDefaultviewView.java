/**
 * 
 */
package caf.war.StudentTaskV2.studenttaskv2relatedtasksview;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

import org.apache.commons.lang3.StringUtils;

import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.portal.framework.impl.PortalServlet;

import caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getstudenttasks_wsd.studtasks;

import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.google.common.base.Strings;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * @author ewatson
 *
 */

@ManagedBean(name = "StudentTaskV2RelatedTasksViewDefaultviewView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "StudentTaskV2RelatedTasksView/default", beanType = BeanType.PAGE)
public class StudentTaskV2RelatedTasksViewDefaultviewView  extends   com.webmethods.caf.faces.bean.BasePageBean {

	private static final long serialVersionUID = 1L;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {};
	
	private transient caf.war.StudentTaskV2.studenttaskv2relatedtasksview.StudentTaskV2RelatedTasksView studentTaskV2RelatedTasksView = null;
	private transient caf.war.StudentTaskV2.studenttaskv2view.StudentTaskV2ViewDefaultviewView studentTaskV2ViewDefaultviewView = null;

	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;	
	}

	public caf.war.StudentTaskV2.studenttaskv2relatedtasksview.StudentTaskV2RelatedTasksView getStudentTaskV2RelatedTasksView()  {
		if (studentTaskV2RelatedTasksView == null) {
		    studentTaskV2RelatedTasksView = (caf.war.StudentTaskV2.studenttaskv2relatedtasksview.StudentTaskV2RelatedTasksView)resolveExpression("#{StudentTaskV2RelatedTasksView}");
		}
		return studentTaskV2RelatedTasksView;
	}
	
	public caf.war.StudentTaskV2.studenttaskv2view.StudentTaskV2ViewDefaultviewView getStudentTaskV2ViewDefaultviewView()  {
		if (studentTaskV2ViewDefaultviewView == null) {
			studentTaskV2ViewDefaultviewView = (caf.war.StudentTaskV2.studenttaskv2view.StudentTaskV2ViewDefaultviewView)resolveExpression("#{StudentTaskV2ViewDefaultviewView}");
		}
		return studentTaskV2ViewDefaultviewView;
	}
	
	
	
	
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();

		try {
			setStudCrseYearId(this.getStudentTaskV2RelatedTasksView().getStud_crse_year_ref());
			log("*****************StudCrseYearId = " + getStudCrseYearId());
			setUserPrincipal(this.getFacesContext().getExternalContext().getUserPrincipal().getName());
			log("*******************USERID = " + getUserPrincipal());
		} catch (Exception e) {
			log(e);
		}
		
		getStudentTaskV2ViewDefaultviewView().getIsApplicationNew().getParameters().getIsApplicationNew().setStudCrseYearId(getStudCrseYearId());
		getStudentTaskV2ViewDefaultviewView().getIsApplicationNew().refresh();
		this.setIsApplicationNew(getStudentTaskV2ViewDefaultviewView().getIsApplicationNew().getResult().getApplicationNew());
		log("*****************isApplicationNew = " + getIsApplicationNew());
		// get current stud task list
		this.getStudentRelatedTasks();
		
	}
		
	
	/**
	 * 
	 */
	private void getStudentRelatedTasks() {
		try {
			String mainTaskId = this.getStudentTaskV2RelatedTasksView().getMain_task_id();
			log("*****************MAIN TASK ID = " + mainTaskId);
			this.setCurrentStudRef(this.getStudentTaskV2RelatedTasksView().getCurrent_stud_ref());
			log("********Current Stud Ref = " + this.getCurrentStudRef());

			
			if (!Strings.isNullOrEmpty(this.getCurrentStudRef()) && !Strings.isNullOrEmpty(mainTaskId) ) {
				// get the active tasks
				this.getGetStudentTasks().getParameters().getGetStudentTasks().setStudRefNo(this.getCurrentStudRef());
				this.getGetStudentTasks().refresh();

				studtasks[] stasks = this.getGetStudentTasks().getResult();
				ArrayList<CurrentStudentTask> currTasks = new ArrayList<CurrentStudentTask>();

				if (stasks.length > 0) {
					for (int i = 0; i < stasks.length; i++) {
						// Don't include the current task or any selected for complete 
						if (!stasks[i].getTaskID().equals(mainTaskId) 
								&& !stasks[i].getTaskID().equals(PortalServlet.getCurrentRequest().getParameter("selectedTaskID"))) {
							CurrentStudentTask currTask = new CurrentStudentTask(stasks[i].getTaskID(), stasks[i].getName(),
									stasks[i].getLastAcceptedBy(), stasks[i].getAssignedToList(), stasks[i].getCreatedDate(), null, stasks[i].getTaskType(), 
									stasks[i].getWorkQ(), stasks[i].getTaskTypeDisplayLabel());
							log("*****************TASK ID = " + stasks[i].getTaskID());
							log("*****************TASK TYPE = " + stasks[i].getTaskType());
							log("*****************TASK DataUserID = " + stasks[i].getTaskDataUserID());
							log("*****************TASK TYPE LABEL = " + stasks[i].getTaskTypeDisplayLabel());
							
							// Check if complete disabled is true - application is new & cannot complete and it's NOT an enquiry
							if (getIsApplicationNew() && !stasks[i].getTaskType().equalsIgnoreCase("STUDENTENQUIRY")) {
								currTask.setUserCanAccept(false);
								log("*****************Application is NEW & NOT enquiry userCanAccept = " + currTask.getUserCanAccept());
							} else {
								// Check If this is a QA task and UserPrincipal equals taskDataUserID then userCanAccept should be false i.e. a user cannot QA their own work.
								if (StringUtils.isNotEmpty(stasks[i].getTaskDataUserID())) {
									if (stasks[i].getTaskType().contains("QA") || stasks[i].getTaskType().contains("REWORK")) {
										currTask.setUserCanAccept(false);
										log("*****************Task is QA or REWORK so userCanAccept = " + currTask.getUserCanAccept());
									}
								}
								
								// Check to see if this task has already been accepted by this or another user
								if (StringUtils.isNotEmpty(stasks[i].getLastAcceptedBy())) {
									if (Objects.isNull(currTask.getUserCanAccept()) && getUserPrincipal().equalsIgnoreCase(stasks[i].getLastAcceptedBy())) {
										currTask.setUserCanAccept(true);
										log("*****************Task is already accepted by current user userCanAccept = " + currTask.getUserCanAccept());
									} else if (Objects.isNull(currTask.getUserCanAccept()) && !getUserPrincipal().equalsIgnoreCase(stasks[i].getLastAcceptedBy())) {
										currTask.setUserCanAccept(false);
										log("*****************Task is already accepted by another user userCanAccept = " + currTask.getUserCanAccept());
									}
								}
								
								// If userCanAccept hasn't already been set check if the user is in any of the roles in the assignedToList of the task
								if (Objects.isNull(currTask.getUserCanAccept()) 
										&& getStudentTaskHelper().isNamedUserInRole(getUserPrincipal(), getWorkQueuefromAssignedTo(stasks[i].getAssignedToList()))) {
									currTask.setUserCanAccept(true);
									log("*****************AcceptList is empty & current user has role userCanAccept = " + currTask.getUserCanAccept());
								}
								
//								if (Objects.isNull(currTask.getUserCanAccept()) && Arrays.asList(stasks[i].getAssignedToList()).contains(getUserPrincipal())) {
//									currTask.setUserCanAccept(true);
//											
//								}
								
								if (Objects.isNull(currTask.getUserCanAccept())) {
									currTask.setUserCanAccept(false);
									log("*****************User has no permissions userCanAccept = " + currTask.getUserCanAccept());
								}
								
							}
							currTasks.add(currTask);
							currTask = null;
						}
					}
					
					this.setCurrentStudentTasks(currTasks);
				}
			}

		} catch (Exception e) {
			log(e);
		}

	}
	
	private String getWorkQueuefromAssignedTo(String[] assignedTo) {
		
		String workQ = StringUtils.EMPTY; 
		
		if (!Objects.isNull(assignedTo)) {
			List<String> assignedList = Arrays.asList(assignedTo); // assignedList.stream().anyMatch(s -> s.endsWith("WQ")); // for 1.8 update
			if (!assignedList.isEmpty()) {

				for (String listEntry : assignedList) {
					if (listEntry.endsWith("WQ")) {
						workQ = listEntry;
					}
				}
			}
		}
		return workQ;
	}
	
	public String completeRelatedTaskFromUI() {
	    // Get the selected row task
		String selectedTaskID = PortalServlet.getCurrentRequest().getParameter("selectedTaskID");
		String taskType = StringUtils.EMPTY;
		String workQ = StringUtils.EMPTY;
		for (CurrentStudentTask task : getCurrentStudentTasks()) {
			if (task.getTaskID().equalsIgnoreCase(selectedTaskID)) {
				taskType =  task.getTaskType();
				workQ = task.getWorkQ();
			}
		}
		log("************selectedTaskID " + selectedTaskID);
		log("************taskType " + taskType);
		
		getCompleteRelatedTask().getParameters().getCompleteRelatedTask().setTaskID(selectedTaskID);
		getCompleteRelatedTask().getParameters().getCompleteRelatedTask().setUserID(getUserPrincipal());
		getCompleteRelatedTask().refresh();
		
		getStudentTaskV2ViewDefaultviewView().auditEmployeeActivity(taskType, workQ);
	    
		return null;
	}
	
	
	// Not implemented as task is deleted & completed is in audit history
//	/**
//	 * This method creates a TaskWorkFlowHistory object for the appropriate action performed
//	 * @param workFlowActionType
//	 * @return taskWorkFlowHistoryItem
//	 */
//	private STEPS_UI_Student_Task_Docs_TaskWorkFlowHistory createTaskWorkFlowHistoryItem(String workFlowActionType, String taskID, String taskType) {
//		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
//		//Set up a new STEPS_UI_Tasks_Docs_TaskWorkFlowHistory document, populate it and add it to the list
//		STEPS_UI_Student_Task_Docs_TaskWorkFlowHistory taskWorkFlowHistoryItem = new STEPS_UI_Student_Task_Docs_TaskWorkFlowHistory();
//		String date = sdf.format(new java.util.Date());
//		taskWorkFlowHistoryItem.setAction(workFlowActionType);		
//		taskWorkFlowHistoryItem.setDate(date);
//		taskWorkFlowHistoryItem.setTask_id(taskID);
//		taskWorkFlowHistoryItem.setTask_type(taskType);
//		taskWorkFlowHistoryItem.setUser(getUserPrincipal());
//		return taskWorkFlowHistoryItem;
//	}
//
	
	private ArrayList<CurrentStudentTask> currentStudTasks = null;
	private String currentStudRef;
	private Boolean isApplicationNew;
	private String studCrseYearId;
	private String userPrincipal;
	
	
	public ArrayList<CurrentStudentTask> getCurrentStudentTasks()  {
		if (currentStudTasks == null) {
			currentStudTasks = new ArrayList<CurrentStudentTask>();
		}
	
	    resolveDataBinding(CURRENTSTUDTASKS_PROPERTY_BINDINGS, currentStudTasks, "currentStudTasks", false, false);
		return currentStudTasks;
	}
	
	public void setCurrentStudentTasks(ArrayList<CurrentStudentTask> currentStudTasks)  {
		this.currentStudTasks = currentStudTasks;
	}
	/**
	 * @return the currentStudRef
	 */
	public String getCurrentStudRef() {
		return currentStudRef;
	}

	/**
	 * @param currentStudRef the currentStudRef to set
	 */
	public void setCurrentStudRef(String currentStudRef) {
		this.currentStudRef = currentStudRef;
	}

	
	private static final String[][] CURRENTSTUDTASKS_PROPERTY_BINDINGS = new String[][] {};
	private static final String[][] STUDENTTASKSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{studentTasksProvider.rowType}", "caf.war.StudentTaskV2.studenttaskv2overview.CurrentStudentTask"},
		{"#{studentTasksProvider.rowVariable}", "currentStudTask"},
		{"#{studentTasksProvider.list}", "#{StudentTaskV2OverviewDefaultviewView.currentStudentTasks}"},
		{"#{studentTasksProvider.rowIdBinding}", "#{currentStudTask.taskID}"},
	};
	
	private transient com.webmethods.caf.faces.data.object.ListTableContentProvider studentTasksProvider = null;
	private transient caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getstudenttasks_wsd.GetStudentTasks_WSC getStudentTasks = null;
	public com.webmethods.caf.faces.data.object.ListTableContentProvider getStudentTasksProvider()  {
		if (studentTasksProvider == null) {
		    studentTasksProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{StudentTasksProvider}");
		}
	
	    resolveDataBinding(STUDENTTASKSPROVIDER_PROPERTY_BINDINGS, studentTasksProvider, "studentTasksProvider", false, false);
		return studentTasksProvider;
	}

	public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getstudenttasks_wsd.GetStudentTasks_WSC getGetStudentTasks()  {
		if (getStudentTasks == null) {
		    getStudentTasks = (caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getstudenttasks_wsd.GetStudentTasks_WSC)resolveExpression("#{GetStudentTasks}");
		}
	
	    resolveDataBinding(GETSTUDENTTASKS_PROPERTY_BINDINGS, getStudentTasks, "getStudentTasks", false, false);
		return getStudentTasks;
	}
	
	public caf.war.StudentTaskV2.taskclient.StudentTaskV21 getStudentTaskV21()  {
		if (studentTaskV21 == null) {
		    studentTaskV21 = (caf.war.StudentTaskV2.taskclient.StudentTaskV21)resolveExpression("#{StudentTaskV21}");
		}
	
	    resolveDataBinding(STUDENTTASKV21_PROPERTY_BINDINGS, studentTaskV21, "studentTaskV21", false, false);
		return studentTaskV21;
	}
	
	public caf.war.StudentTaskV2.studenttaskv2view.StudentTaskHelper getStudentTaskHelper()  {
		if (studentTaskHelper == null) {
		    studentTaskHelper = (caf.war.StudentTaskV2.studenttaskv2view.StudentTaskHelper)resolveExpression("#{StudentTaskHelper}");
		}
	
	    resolveDataBinding(STUDENTTASKHELPER_PROPERTY_BINDINGS, studentTaskHelper, "studentTaskHelper", false, false);
		return studentTaskHelper;
	}
	
	/**
	 * @return the completeDisabled
	 */
	public Boolean getIsApplicationNew() {
		return isApplicationNew;
	}

	/**
	 * @param completeDisabled the completeDisabled to set
	 */
	public void setIsApplicationNew(Boolean isApplicationNew) {
		this.isApplicationNew = isApplicationNew;
	}

	/**
	 * @return the studCrseYearId
	 */
	public String getStudCrseYearId() {
		return studCrseYearId;
	}

	/**
	 * @param studCrseYearId the studCrseYearId to set
	 */
	public void setStudCrseYearId(String studCrseYearId) {
		this.studCrseYearId = studCrseYearId;
	}

	/**
	 * @return the userPrincipal
	 */
	public String getUserPrincipal() {
		return userPrincipal;
	}

	/**
	 * @param userPrincipal the userPrincipal to set
	 */
	public void setUserPrincipal(String userPrincipal) {
		this.userPrincipal = userPrincipal;
	}


	private caf.war.StudentTaskV2.taskclient.StudentTaskV21 studentTaskV21 = null;
	private static final String[][] STUDENTTASKV21_PROPERTY_BINDINGS = new String[][] {
		{"#{StudentTaskV21.taskID}", "#{StudentTaskV2View.taskID}"},
		{"#{StudentTaskV21.autoAccept}", "false"},
		{"#{StudentTaskV21.adhocRouting}", "false"},
	};
	private static final String[][] GETSTUDENTTASKS_PROPERTY_BINDINGS = new String[][] {
		{"#{getStudentTasks.authCredentials.authenticationMethod}", "1"},
		{"#{getStudentTasks.authCredentials.requiresAuth}", "true"},
		{"#{getStudentTasks.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Task.WSD:getStudentTasks_WSD"},
		{"#{getStudentTasks.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getStudentTasks.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getStudentTasks.parameters.getStudentTasks.studRefNo}", "#{StudentTaskV2RelatedTasksViewDefaultviewView.currentStudRef}"},
	};
	
	private transient caf.war.StudentTaskV2.studenttaskv2view.StudentTaskHelper studentTaskHelper = null;
	private static final String[][] STUDENTTASKHELPER_PROPERTY_BINDINGS = new String[][] {
	};
	private transient caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.completerelatedtask_wsd.CompleteRelatedTask_WSC completeRelatedTask = null;
	private static final String[][] COMPLETERELATEDTASK_PROPERTY_BINDINGS = new String[][] {
		{"#{completeRelatedTask.authCredentials.authenticationMethod}", "1"},
		{"#{completeRelatedTask.authCredentials.requiresAuth}", "true"},
		{"#{completeRelatedTask.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Task.WSD:completeRelatedTask_WSD"},
		{"#{completeRelatedTask.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{completeRelatedTask.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.completerelatedtask_wsd.CompleteRelatedTask_WSC getCompleteRelatedTask()  {
		if (completeRelatedTask == null) {
		    completeRelatedTask = (caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.completerelatedtask_wsd.CompleteRelatedTask_WSC)resolveExpression("#{CompleteRelatedTask}");
		}
	
	    resolveDataBinding(COMPLETERELATEDTASK_PROPERTY_BINDINGS, completeRelatedTask, "completeRelatedTask", false, false);
		return completeRelatedTask;
	}

	
}