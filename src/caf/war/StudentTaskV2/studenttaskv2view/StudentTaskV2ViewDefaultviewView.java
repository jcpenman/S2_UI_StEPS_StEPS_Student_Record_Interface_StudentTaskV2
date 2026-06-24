/**
 * 
 */
package caf.war.StudentTaskV2.studenttaskv2view;

/**
 * @author BSU-User
 *
 */

import com.webmethods.caf.faces.data.dir.PrincipalModel;
import com.webmethods.caf.faces.data.dir.PrincipalModelList;
import com.webmethods.caf.faces.data.task.impl.TaskContentProvider;
import com.webmethods.portal.PortalException;
import com.webmethods.portal.bizPolicy.IContext;
import com.webmethods.portal.bizPolicy.impl.ContextFactory;
import com.webmethods.portal.framework.impl.PortalServlet;

import caf.war.StudentTaskV2.is.document.STEPS_UI_Student_Task_Docs_TaskWorkFlowHistory;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.StringTokenizer;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.validator.ValidatorException;
import javax.servlet.http.HttpServletRequest;

import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "StudentTaskV2ViewDefaultviewView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "StudentTaskV2View/default", beanType = BeanType.PAGE)
public class StudentTaskV2ViewDefaultviewView extends com.webmethods.caf.faces.bean.task.BaseTaskDetailsPageBean {

 
	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;
	private com.webmethods.caf.faces.data.task.TaskDisplayProvider taskDisplayProvider = null;
	private static final String[][] TASKDISPLAYPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{TaskDisplayProvider.taskID}", "#{StudentTaskV2View.taskID}"},
	};
	
	public com.webmethods.caf.faces.data.task.TaskDisplayProvider getTaskDisplayProvider()  {
		if (taskDisplayProvider == null) {
		    taskDisplayProvider = (com.webmethods.caf.faces.data.task.TaskDisplayProvider)resolveExpression("#{TaskDisplayProvider}");
		}
	    resolveDataBinding(TASKDISPLAYPROVIDER_PROPERTY_BINDINGS, taskDisplayProvider, "taskDisplayProvider", false, false);
		return taskDisplayProvider;
	}

    
	/**
	 * Cancel button action handler
	 */
	public String cancelView() {
		try {
			// just redirect to return (finish) url
			String url = getStudentTaskV2View().getFinishUrl();
			if (url != null && url.length() > 0) {
				getFacesContext().getExternalContext().redirect(url);
			}
		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}
	
	/**
	 * Complete button action handler
	 */
	public String completeTask() {
		try {
			if( !getStudentTaskV21().isUpdateable() ){
				String errMsg = "You must accept a task before updating it";	//view.task.pagebean.task.accept.msg
				error(errMsg);
				return null; 
			}

			// do the work
			getAuditCompleteTask().refresh();
			getStudentTaskV21().completeTask(); 
			
			// then redirect to finish url
			//setRequestSource();
			String url = getStudentTaskV2View().getFinishUrl(); 
			if (url != null && url.length() > 0) {
				getFacesContext().getExternalContext().redirect(url);
			}
		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}	

	/**
	 * Submit button action handler
	 */
	public String submitTask() {
		try {
			if( !getStudentTaskV21().isUpdateable() ){
				String errMsg = "You must accept a task before updating it";	//view.task.pagebean.task.accept.msg
				error(errMsg);
				return null; 
			}


			// do the work
			getStudentTaskV21().applyChanges();
		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}

	private PrincipalModelList selectedPrincipalList;

	public PrincipalModelList getPrincipalList() {
		return selectedPrincipalList;
	}
	
	public void setPrincipalList(PrincipalModelList value) {
		this.selectedPrincipalList = value;
	}
	
	/**
	 * Action Event Handler for the control with id='dialogPrincipalAssignTo'
	 */
	public String assignToPrincipals() {
		try {

			// get the current assigned principals for this task
			TaskContentProvider tp = getStudentTaskV21();

			List<String> currentPrincipalList = new ArrayList<String>();
			String[] currentPrincipalIDs = tp.getTaskInfo().getAssignedToList();
			if (currentPrincipalIDs != null && currentPrincipalIDs.length > 0) {
				for (int ix = 0; ix < currentPrincipalIDs.length; ix++) {
					String principalID = currentPrincipalIDs[ix];
					currentPrincipalList.add( principalID );
				}
			}
			
			// get the selected principals from the picker
			if (selectedPrincipalList != null && selectedPrincipalList.size() > 0) {
				// loop and add the selected principals to the existing list
				for (int ix = 0; ix < selectedPrincipalList.size(); ix++) {
					PrincipalModel principalModel = (PrincipalModel) selectedPrincipalList.get(ix);
					String principalID = principalModel.getPrincipalID(); 
					if( !currentPrincipalList.contains( principalID)) {
						currentPrincipalList.add( principalID );
					}
				}
			}
				
			currentPrincipalIDs = currentPrincipalList.toArray( currentPrincipalIDs);
			tp.getTaskInfo().setAssignedToList(currentPrincipalIDs);
			tp.applyChangesNoAccept();
				
		} catch (Exception e) {
			error(e);
			log(e);
		}		
		return null;
	}
	
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
		{"#{StudentTaskV21.reset}", null}
	};
	private transient caf.war.StudentTaskV2.studenttaskv2view.StudentTaskV2View studentTaskV2View = null;
	private caf.war.StudentTaskV2.taskclient.StudentTaskV21 studentTaskV21 = null;
	private static final String[][] STUDENTTASKV21_PROPERTY_BINDINGS = new String[][] {
		{"#{StudentTaskV21.taskID}", "#{StudentTaskV2View.taskID}"},
		{"#{StudentTaskV21.autoAccept}", "false"},
		{"#{StudentTaskV21.adhocRouting}", "false"},
	};
	private transient caf.war.StudentTaskV2.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] {
		{"#{CreateErrorTag.authCredentials.authenticationMethod}", "1"},
		{"#{CreateErrorTag.authCredentials.requiresAuth}", "true"},
	};
	private transient TaskAttributes taskAttributes = null;
	private static final String[][] TASKATTRIBUTES_PROPERTY_BINDINGS = new String[][] {
	};
	private transient Control control = null;
	private static final String[][] CONTROL_PROPERTY_BINDINGS = new String[][] {
	};
	private transient RouteToRequest routeToRequest = null;
	private static final String[][] ROUTETOREQUEST_PROPERTY_BINDINGS = new String[][] {
	};
	private transient PendRequest pendRequest = null;
	private static final String[][] PENDREQUEST_PROPERTY_BINDINGS = new String[][] {
	};
	private transient Timer timer = null;
	private static final String[][] TIMER_PROPERTY_BINDINGS = new String[][] {
	};
	private transient caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getqacount_wsd.GetQACount_WSC getQACount = null;
	private static final String[][] GETQACOUNT_PROPERTY_BINDINGS = new String[][] {
		{"#{getQACount.authCredentials.authenticationMethod}", "1"},
		{"#{getQACount.authCredentials.requiresAuth}", "true"},
		{"#{getQACount.autoRefresh}", "false"},
		{"#{getQACount.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Task.WSD:getQACount_WSD"},
		{"#{getQACount.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getQACount.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.setqacount_wsd.SetQACount_WSC setQACount = null;
	private static final String[][] SETQACOUNT_PROPERTY_BINDINGS = new String[][] {
		{"#{setQACount.authCredentials.authenticationMethod}", "1"},
		{"#{setQACount.authCredentials.requiresAuth}", "true"},
		{"#{setQACount.autoRefresh}", "false"},
		{"#{setQACount.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Task.WSD:setQACount_WSD"},
		{"#{setQACount.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{setQACount.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.incrementfailedqa_wsd.IncrementFailedQA_WSC incrementFailedQA = null;
	private static final String[][] INCREMENTFAILEDQA_PROPERTY_BINDINGS = new String[][] {
		{"#{incrementFailedQA.authCredentials.authenticationMethod}", "1"},
		{"#{incrementFailedQA.authCredentials.requiresAuth}", "true"},
		{"#{incrementFailedQA.autoRefresh}", "false"},
		{"#{incrementFailedQA.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Task.WSD:incrementFailedQA_WSD"},
		{"#{incrementFailedQA.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{incrementFailedQA.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{incrementFailedQA.parameters.incFailedQA.userID}", "#{facesContext.externalContext.userPrincipal.name}"},
	};
	private transient caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getworkqueues_wsd.GetWorkQueues_WSC getWorkQueues = null;
	private static final String[][] GETWORKQUEUES_PROPERTY_BINDINGS = new String[][] {
		{"#{getWorkQueues.authCredentials.authenticationMethod}", "1"},
		{"#{getWorkQueues.authCredentials.requiresAuth}", "true"},
		{"#{getWorkQueues.autoRefresh}", "false"},
		{"#{getWorkQueues.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Task.WSD:getWorkQueues_WSD"},
		{"#{getWorkQueues.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getWorkQueues.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettaskpendstatuses_wsd.GetTaskPendStatuses_WSC getTaskPendStatuses = null;
	private static final String[][] GETTASKPENDSTATUSES_PROPERTY_BINDINGS = new String[][] {
		{"#{getTaskPendStatuses.authCredentials.authenticationMethod}", "1"},
		{"#{getTaskPendStatuses.authCredentials.requiresAuth}", "true"},
		{"#{getTaskPendStatuses.autoRefresh}", "false"},
		{"#{getTaskPendStatuses.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Task.WSD:getTaskPendStatuses_WSD"},
		{"#{getTaskPendStatuses.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getTaskPendStatuses.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd.GetTaskTypeCategories_WSC getTaskTypeCategories = null;
	private transient caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getreassignreason_wsd.GetReassignmentReasons_WSC getReassignmentReasons = null;
	private static final String[][] GETREASSIGNMENTREASONS_PROPERTY_BINDINGS = new String[][] {
		{"#{getReassignmentReasons.authCredentials.authenticationMethod}", "1"},
		{"#{getReassignmentReasons.authCredentials.requiresAuth}", "true"},
		{"#{getReassignmentReasons.autoRefresh}", "false"},
		{"#{getReassignmentReasons.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Task.WSD:getReassignReason_WSD"},
		{"#{getReassignmentReasons.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getReassignmentReasons.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntotlq_wsd.ReassignToTLQ_WSC reassignToTLQ = null;
	private transient caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntowq_wsd.ReassignToWorkQ_WSC reassignToWorkQ = null;
	private static final String[][] REASSIGNTOWORKQ_PROPERTY_BINDINGS = new String[][] {
		{"#{reassignToWorkQ.authCredentials.authenticationMethod}", "1"},
		{"#{reassignToWorkQ.authCredentials.requiresAuth}", "true"},
		{"#{reassignToWorkQ.autoRefresh}", "false"},
		{"#{reassignToWorkQ.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Task.WSD:reassignToWQ_WSD"},
		{"#{reassignToWorkQ.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{reassignToWorkQ.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntouser_wsd.ReassignToUser_WSC reassignToUser = null;
	private static final String[][] REASSIGNTOUSER_PROPERTY_BINDINGS = new String[][] {
		{"#{reassignToUser.authCredentials.authenticationMethod}", "1"},
		{"#{reassignToUser.authCredentials.requiresAuth}", "true"},
		{"#{reassignToUser.autoRefresh}", "false"},
		{"#{reassignToUser.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Task.WSD:reassignToUser_WSD"},
		{"#{reassignToUser.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{reassignToUser.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient caf.war.StudentTaskV2.wsclient.steps_ui_core.employeeactivity.wsd.auditemployeeactivitywsd.AuditEmployeeActivity_WSC auditEmployeeActivity = null;
	private static final String[][] AUDITEMPLOYEEACTIVITY_PROPERTY_BINDINGS = new String[][] {
		{"#{auditEmployeeActivity.authCredentials.authenticationMethod}", "1"},
		{"#{auditEmployeeActivity.authCredentials.requiresAuth}", "true"},
		{"#{auditEmployeeActivity.autoRefresh}", "false"},
		{"#{auditEmployeeActivity.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Core.EmployeeActivity.WSD:auditEmployeeActivityWSD"},
		{"#{auditEmployeeActivity.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{auditEmployeeActivity.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	private transient caf.war.StudentTaskV2.wsclient.steps_discovererreporting.wsd.auditcompletetask_wsd.AuditCompleteTask_WSC auditCompleteTask = null;
	private static final String[][] AUDITCOMPLETETASK_PROPERTY_BINDINGS = new String[][] {
		{"#{auditCompleteTask.authCredentials.authenticationMethod}", "1"},
		{"#{auditCompleteTask.authCredentials.requiresAuth}", "true"},
		{"#{auditCompleteTask.autoRefresh}", "false"},
		{"#{auditCompleteTask.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/StEPS_DiscovererReporting.WSD:auditCompleteTask_WSD"},
		{"#{auditCompleteTask.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{auditCompleteTask.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{auditCompleteTask.parameters.auditCompleteTask.taskId}", "#{StudentTaskV2ViewDefaultviewView.studentTaskV21.taskID}"},
		{"#{auditCompleteTask.parameters.auditCompleteTask.employeeId}", "#{facesContext.externalContext.userPrincipal.name}"},
	};
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider categoriesByTaskTypeProvider = null;
	private static final String[][] CATEGORIESBYTASKTYPEPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{categoriesByTaskTypeProvider.rowVariable}", "categoriesByTaskType"},
		{"#{categoriesByTaskTypeProvider.valueBinding}", "#{categoriesByTaskType.categoryName}"},
		{"#{categoriesByTaskTypeProvider.labelBinding}", "#{categoriesByTaskType.categoryNameDisplayLabel}"},
		{"#{categoriesByTaskTypeProvider.array}", "#{StudentTaskV2InboxBarDefaultviewView.getTaskTypeCategories.result.categoriesByTaskType}"},
	};
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider workQueuesProvider = null;
	private static final String[][] WORKQUEUESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{workQueuesProvider.rowVariable}", "workQueue"},
		{"#{workQueuesProvider.valueBinding}", "#{workQueue.value}"},
		{"#{workQueuesProvider.labelBinding}", "#{workQueue.label}"},
		{"#{workQueuesProvider.array}", "#{StudentTaskV2ViewDefaultviewView.getWorkQueues.result.workQueues}"},
	};
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider taskPendStatusProvider = null;
	private static final String[][] TASKPENDSTATUSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{taskPendStatusProvider.rowVariable}", "taskPendStatu"},
		{"#{taskPendStatusProvider.valueBinding}", "#{taskPendStatu.value}"},
		{"#{taskPendStatusProvider.labelBinding}", "#{taskPendStatu.label}"},
		{"#{taskPendStatusProvider.array}", "#{StudentTaskV2ViewDefaultviewView.getTaskPendStatuses.result.taskPendStatus}"},
	};
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider reassignTLQReasonsProvider = null;
	private static final String[][] REASSIGNTLQREASONSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ReassignTLQReasonsProvider.rowVariable}", "reassignTLQReason"},
		{"#{ReassignTLQReasonsProvider.valueBinding}", "#{reassignTLQReason}"},
		{"#{ReassignTLQReasonsProvider.labelBinding}", "#{reassignTLQReason}"},
		{"#{ReassignTLQReasonsProvider.list}", "#{StudentTaskV2ViewDefaultviewView.routeToRequest.reassignTLQReasons}"},
	};
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider reassignWQReasonsProvider = null;
	private static final String[][] REASSIGNWQREASONSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ReassignWQReasonsProvider.rowVariable}", "reassignWQReason"},
		{"#{ReassignWQReasonsProvider.valueBinding}", "#{reassignWQReason}"},
		{"#{ReassignWQReasonsProvider.labelBinding}", "#{reassignWQReason}"},
		{"#{ReassignWQReasonsProvider.list}", "#{StudentTaskV2ViewDefaultviewView.routeToRequest.reassignWQReasons}"},
	};
	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider reassignUserReasonsProvider = null;
	private static final String[][] REASSIGNUSERREASONSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{ReassignUserReasonsProvider.rowVariable}", "reassignUserReason"},
		{"#{ReassignUserReasonsProvider.valueBinding}", "#{reassignUserReason}"},
		{"#{ReassignUserReasonsProvider.labelBinding}", "#{reassignUserReason}"},
		{"#{ReassignUserReasonsProvider.list}", "#{StudentTaskV2ViewDefaultviewView.routeToRequest.reassignUserReasons}"},
	};
	private java.lang.Boolean renderPage;
	private transient caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.isapplicationnew_wsd.IsApplicationNew_WSC isApplicationNew = null;
	private static final String[][] ISAPPLICATIONNEW_PROPERTY_BINDINGS = new String[][] {
		{"#{isApplicationNew.authCredentials.authenticationMethod}", "1"},
		{"#{isApplicationNew.authCredentials.requiresAuth}", "true"},
		{"#{isApplicationNew.autoRefresh}", "false"},
		{"#{isApplicationNew.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Task.WSD:isApplicationNew_WSD"},
		{"#{isApplicationNew.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{isApplicationNew.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{isApplicationNew.parameters.isApplicationNew.studCrseYearId}", "#{StudentTaskV2ViewDefaultviewView.studentTaskV21.taskData.student_Data.studCrseYearId}"},
	};
	private static final String[][] GETTASKTYPECATEGORIES_PROPERTY_BINDINGS = new String[][] {
		{"#{getTaskTypeCategories.authCredentials.authenticationMethod}", "1"},
		{"#{getTaskTypeCategories.authCredentials.requiresAuth}", "true"},
		{"#{getTaskTypeCategories.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getTaskTypeCategories.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getTaskTypeCategories.autoRefresh}", "false"},
		{"#{getTaskTypeCategories.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Task.WSD:getTaskTypeCategories_WSD"},
		{"#{getTaskTypeCategories.parameters.getCategoriesByTaskType.taskType}", "#{StudentTaskV2ViewDefaultviewView.taskAttributes.taskType}"},
	};
	private static final String[][] REASSIGNTOTLQ_PROPERTY_BINDINGS = new String[][] {
		{"#{reassignToTLQ.authCredentials.authenticationMethod}", "1"},
		{"#{reassignToTLQ.authCredentials.requiresAuth}", "true"},
		{"#{reassignToTLQ.autoRefresh}", "false"},
		{"#{reassignToTLQ.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Task.WSD:reassignToTLQ_WSD"},
		{"#{reassignToTLQ.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{reassignToTLQ.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};
	
	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		    this.getTaskAttributes().release();
			this.getPendRequest().release();
			this.getRouteToRequest().release();
			this.getControl().release();
			this.getControl().setIsProcessorUser(this.getFacesContext().getExternalContext().isUserInRole("ProcessingAllRoles"));
			this.getTimer().release();
			this.refreshTimerInfo();
		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;	
	}
	
	/**
	 * This method is responsible for updating the portlet's data items from the preferences & running the main getter services
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		try {
			if (this.isValidTask()) {
				this.refreshReassignmentReasons();
				HttpServletRequest request = (HttpServletRequest) this.getFacesContext().getExternalContext().getRequest();
				String taskAction = (String) request.getParameter("taskAction");
				if (taskAction != null && taskAction.length() > 0) {
					this.auditTaskWorkFlow(taskAction);
				}
				this.refreshTask();
				this.getStudentTaskV21().applyChanges();
				this.updateTaskAttributes();
				this.getControl().getButtonGroupController().updateButtonGroups(this.getTaskAttributes(), this.getStudentTaskV2View().getEditMode());
				this.updateVariables();
				this.refreshMenuInfo();
				this.refreshTimerInfo();
				this.refreshTask();
			}
		} catch (Exception ex) {
			error(ex);
			log(ex);
		}

	}
	
	/**
	 * This method is responsible for resetting the shared messaging data and clearing any errors from the services.
	 */
	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		this.getControl().setErrorDialogScript("");
	}


	/**
	 * This method updates the information for the Timer functionality
	 */
	private void refreshTimerInfo() {
		this.updateLastRequestTime();
		this.updateInactivityTime();
	}
	
	/**
	 * This method updates the Last Request Time
	 */
	private void updateLastRequestTime() {
		Date now = new Date();
		SimpleDateFormat formatter = new SimpleDateFormat("HH:mm:ss");
		String time = formatter.format(now);
		this.getTimer().setLastRequestTime(time);
	}
	
	/**
	 * This method updates the Inactivity Time
	 */
	private void updateInactivityTime() {
		int inactivityTime = 0;
		try {
			if(this.getStudentTaskV2View().getInactiveTime() != null && !(this.getStudentTaskV2View().getInactiveTime().equalsIgnoreCase("")) 
					&& !(Integer.parseInt(this.getStudentTaskV2View().getInactiveTime()) < 1)) {
				inactivityTime = Integer.parseInt(this.getStudentTaskV2View().getInactiveTime());
			} else {
				inactivityTime = 1000;
			}

		} catch (Exception e) {
			log(e);
		}
		this.getTimer().setInactivityTime(Integer.toString(inactivityTime));
	}
	
	/**
	 * This method checks if the user is in the Student Record Interface to process a task
	 * and display/hide the portlet appropriately
	 * @return validTask
	 */
	private boolean isValidTask() {
		boolean validTask = false;
		try {
			String taskID = this.getStudentTaskV21().getTaskInfo().getTaskID();
			Boolean renderPortlet = this.getStudentTaskV2View().getRenderPortlet();
			if (taskID != null && taskID.length() > 0 && renderPortlet != null && renderPortlet) {
				validTask = true;
			}
		} catch(Exception ex) {
			log(ex.toString());
		}
		return validTask;
	}
	
	/**
	 * This method updates the beans that populate the drop down menus in the portlet
	 */
	private void refreshReassignmentReasons() {
		this.getRouteToRequest().getReassignWQReasons().clear();
		this.getRouteToRequest().getReassignTLQReasons().clear();
		this.getRouteToRequest().getReassignUserReasons().clear();
		this.getGetReassignmentReasons().refresh();
		caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getreassignreason_wsd.GenericDD[] reassignmentReasons = this.getGetReassignmentReasons().getResult().getReassignReason();

		for(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getreassignreason_wsd.GenericDD reassignReason : reassignmentReasons) {
			if(reassignReason.getValue().equalsIgnoreCase("WQ")) {
				this.getRouteToRequest().getReassignWQReasons().add(reassignReason.getLabel());
			} else if(reassignReason.getValue().equalsIgnoreCase("TLQ")) {
				this.getRouteToRequest().getReassignTLQReasons().add(reassignReason.getLabel());
			} else { // User
				this.getRouteToRequest().getReassignUserReasons().add(reassignReason.getLabel());
			}
		}
	}
	
	/**
	 * This method updates the task attributes bean with the latest information from the Default view bean
	 */
	private void updateTaskAttributes() {
		try {
			this.getTaskAttributes().update(this.getStudentTaskV21().getTaskData().getTask_Data(), this.getStudentTaskV21().getTaskInfo().getAssignedToList());
		} catch (Exception e) {
			log(e);
		}			
	}

	/**
	 * This method copies the value of the portlets preferences to the data items in the Default View Bindings
	 */
	private void updateVariables() {
		try {
			this.getStudentTaskV2View().setStud_ref_no(this.getStudentTaskV21().getTaskData().getStudent_Data().getStudRefNum());
			this.getStudentTaskV2View().setStud_crse_year_id(this.getStudentTaskV21().getTaskData().getStudent_Data().getStudCrseYearId());	
		} catch(Exception ex) {
			log(ex.toString());
		}
	}

	/**
	 * This method invokes the services used to populate the drop down menus in the portlet
	 */
	private void refreshMenuInfo() {
		this.refreshReassignmentReasons();
		this.getGetTaskPendStatuses().refresh();
		this.getGetTaskTypeCategories().refresh();
	}
	


	public caf.war.StudentTaskV2.studenttaskv2view.StudentTaskV2View getStudentTaskV2View()  {
		if (studentTaskV2View == null) {
		    studentTaskV2View = (caf.war.StudentTaskV2.studenttaskv2view.StudentTaskV2View)resolveExpression("#{StudentTaskV2View}");
		}
		return studentTaskV2View;
	}


	public caf.war.StudentTaskV2.taskclient.StudentTaskV21 getStudentTaskV21()  {
		if (studentTaskV21 == null) {
		    studentTaskV21 = (caf.war.StudentTaskV2.taskclient.StudentTaskV21)resolveExpression("#{StudentTaskV21}");
		}
	
	    resolveDataBinding(STUDENTTASKV21_PROPERTY_BINDINGS, studentTaskV21, "studentTaskV21", false, false);
		return studentTaskV21;
	}


	public caf.war.StudentTaskV2.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag()  {
		if (createErrorTag == null) {
		    createErrorTag = (caf.war.StudentTaskV2.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC)resolveExpression("#{CreateErrorTag}");
		}
	
	    resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}


	public TaskAttributes getTaskAttributes()  {
		if (taskAttributes == null) {
		    taskAttributes = (TaskAttributes)resolveExpression("#{TaskAttributes}");
		}
	
	    resolveDataBinding(TASKATTRIBUTES_PROPERTY_BINDINGS, taskAttributes, "taskAttributes", false, false);
		return taskAttributes;
	}


	public Control getControl()  {
		if (control == null) {
		    control = (Control)resolveExpression("#{Control}");
		}
	
	    resolveDataBinding(CONTROL_PROPERTY_BINDINGS, control, "control", false, false);
		return control;
	}


	public RouteToRequest getRouteToRequest()  {
		if (routeToRequest == null) {
		    routeToRequest = (RouteToRequest)resolveExpression("#{RouteToRequest}");
		}
	
	    resolveDataBinding(ROUTETOREQUEST_PROPERTY_BINDINGS, routeToRequest, "routeToRequest", false, false);
		return routeToRequest;
	}


	public PendRequest getPendRequest()  {
		if (pendRequest == null) {
		    pendRequest = (PendRequest)resolveExpression("#{PendRequest}");
		}
	
	    resolveDataBinding(PENDREQUEST_PROPERTY_BINDINGS, pendRequest, "pendRequest", false, false);
		return pendRequest;
	}


	public Timer getTimer()  {
		if (timer == null) {
		    timer = (Timer)resolveExpression("#{Timer}");
		}
	
	    resolveDataBinding(TIMER_PROPERTY_BINDINGS, timer, "timer", false, false);
		return timer;
	}


	public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getqacount_wsd.GetQACount_WSC getGetQACount()  {
		if (getQACount == null) {
		    getQACount = (caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getqacount_wsd.GetQACount_WSC)resolveExpression("#{GetQACount}");
		}
	
	    resolveDataBinding(GETQACOUNT_PROPERTY_BINDINGS, getQACount, "getQACount", false, false);
		return getQACount;
	}


	public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.setqacount_wsd.SetQACount_WSC getSetQACount()  {
		if (setQACount == null) {
		    setQACount = (caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.setqacount_wsd.SetQACount_WSC)resolveExpression("#{SetQACount}");
		}
	
	    resolveDataBinding(SETQACOUNT_PROPERTY_BINDINGS, setQACount, "setQACount", false, false);
		return setQACount;
	}


	public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.incrementfailedqa_wsd.IncrementFailedQA_WSC getIncrementFailedQA()  {
		if (incrementFailedQA == null) {
		    incrementFailedQA = (caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.incrementfailedqa_wsd.IncrementFailedQA_WSC)resolveExpression("#{IncrementFailedQA}");
		}
	
	    resolveDataBinding(INCREMENTFAILEDQA_PROPERTY_BINDINGS, incrementFailedQA, "incrementFailedQA", false, false);
		return incrementFailedQA;
	}


	public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getworkqueues_wsd.GetWorkQueues_WSC getGetWorkQueues()  {
		if (getWorkQueues == null) {
		    getWorkQueues = (caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getworkqueues_wsd.GetWorkQueues_WSC)resolveExpression("#{GetWorkQueues}");
		}
	
	    resolveDataBinding(GETWORKQUEUES_PROPERTY_BINDINGS, getWorkQueues, "getWorkQueues", false, false);
		return getWorkQueues;
	}


	public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettaskpendstatuses_wsd.GetTaskPendStatuses_WSC getGetTaskPendStatuses()  {
		if (getTaskPendStatuses == null) {
		    getTaskPendStatuses = (caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettaskpendstatuses_wsd.GetTaskPendStatuses_WSC)resolveExpression("#{GetTaskPendStatuses}");
		}
	
	    resolveDataBinding(GETTASKPENDSTATUSES_PROPERTY_BINDINGS, getTaskPendStatuses, "getTaskPendStatuses", false, false);
		return getTaskPendStatuses;
	}
	
	public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd.GetTaskTypeCategories_WSC getGetTaskTypeCategories()  {
		if (getTaskTypeCategories == null) {
		    getTaskTypeCategories = (caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd.GetTaskTypeCategories_WSC)resolveExpression("#{GetTaskTypeCategories}");
		}
	
	    resolveDataBinding(GETTASKTYPECATEGORIES_PROPERTY_BINDINGS, getTaskTypeCategories, "getTaskTypeCategories", false, false);
		return getTaskTypeCategories;
	}


	public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getreassignreason_wsd.GetReassignmentReasons_WSC getGetReassignmentReasons()  {
		if (getReassignmentReasons == null) {
		    getReassignmentReasons = (caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getreassignreason_wsd.GetReassignmentReasons_WSC)resolveExpression("#{GetReassignmentReasons}");
		}
	
	    resolveDataBinding(GETREASSIGNMENTREASONS_PROPERTY_BINDINGS, getReassignmentReasons, "getReassignmentReasons", false, false);
		return getReassignmentReasons;
	}


	public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntotlq_wsd.ReassignToTLQ_WSC getReassignToTLQ()  {
		if (reassignToTLQ == null) {
		    reassignToTLQ = (caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntotlq_wsd.ReassignToTLQ_WSC)resolveExpression("#{ReassignToTLQ}");
		}
	
	    resolveDataBinding(REASSIGNTOTLQ_PROPERTY_BINDINGS, reassignToTLQ, "reassignToTLQ", false, false);
		return reassignToTLQ;
	}


	public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntowq_wsd.ReassignToWorkQ_WSC getReassignToWorkQ()  {
		if (reassignToWorkQ == null) {
		    reassignToWorkQ = (caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntowq_wsd.ReassignToWorkQ_WSC)resolveExpression("#{ReassignToWorkQ}");
		}
	
	    resolveDataBinding(REASSIGNTOWORKQ_PROPERTY_BINDINGS, reassignToWorkQ, "reassignToWorkQ", false, false);
		return reassignToWorkQ;
	}


	public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntouser_wsd.ReassignToUser_WSC getReassignToUser()  {
		if (reassignToUser == null) {
		    reassignToUser = (caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.reassigntouser_wsd.ReassignToUser_WSC)resolveExpression("#{ReassignToUser}");
		}
	
	    resolveDataBinding(REASSIGNTOUSER_PROPERTY_BINDINGS, reassignToUser, "reassignToUser", false, false);
		return reassignToUser;
	}


	public caf.war.StudentTaskV2.wsclient.steps_ui_core.employeeactivity.wsd.auditemployeeactivitywsd.AuditEmployeeActivity_WSC getAuditEmployeeActivity()  {
		if (auditEmployeeActivity == null) {
		    auditEmployeeActivity = (caf.war.StudentTaskV2.wsclient.steps_ui_core.employeeactivity.wsd.auditemployeeactivitywsd.AuditEmployeeActivity_WSC)resolveExpression("#{AuditEmployeeActivity}");
		}
	
	    resolveDataBinding(AUDITEMPLOYEEACTIVITY_PROPERTY_BINDINGS, auditEmployeeActivity, "auditEmployeeActivity", false, false);
		return auditEmployeeActivity;
	}


	public caf.war.StudentTaskV2.wsclient.steps_discovererreporting.wsd.auditcompletetask_wsd.AuditCompleteTask_WSC getAuditCompleteTask()  {
		if (auditCompleteTask == null) {
		    auditCompleteTask = (caf.war.StudentTaskV2.wsclient.steps_discovererreporting.wsd.auditcompletetask_wsd.AuditCompleteTask_WSC)resolveExpression("#{AuditCompleteTask}");
		}
	
	    resolveDataBinding(AUDITCOMPLETETASK_PROPERTY_BINDINGS, auditCompleteTask, "auditCompleteTask", false, false);
		return auditCompleteTask;
	}
	
	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getCategoriesByTaskTypeProvider()  {
		if (categoriesByTaskTypeProvider == null) {
		    categoriesByTaskTypeProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{CategoriesByTaskTypeProvider}");
		}
	
	    resolveDataBinding(CATEGORIESBYTASKTYPEPROVIDER_PROPERTY_BINDINGS, categoriesByTaskTypeProvider, "categoriesByTaskTypeProvider", false, false);
		return categoriesByTaskTypeProvider;
	}


	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getWorkQueuesProvider()  {
		if (workQueuesProvider == null) {
		    workQueuesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{WorkQueuesProvider}");
		}
	
	    resolveDataBinding(WORKQUEUESPROVIDER_PROPERTY_BINDINGS, workQueuesProvider, "workQueuesProvider", false, false);
		return workQueuesProvider;
	}


	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getTaskPendStatusProvider()  {
		if (taskPendStatusProvider == null) {
		    taskPendStatusProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{TaskPendStatusProvider}");
		}
	
	    resolveDataBinding(TASKPENDSTATUSPROVIDER_PROPERTY_BINDINGS, taskPendStatusProvider, "taskPendStatusProvider", false, false);
		return taskPendStatusProvider;
	}


	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getReassignTLQReasonsProvider()  {
		if (reassignTLQReasonsProvider == null) {
		    reassignTLQReasonsProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{ReassignTLQReasonsProvider}");
		}
	
	    resolveDataBinding(REASSIGNTLQREASONSPROVIDER_PROPERTY_BINDINGS, reassignTLQReasonsProvider, "reassignTLQReasonsProvider", false, false);
		return reassignTLQReasonsProvider;
	}


	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getReassignWQReasonsProvider()  {
		if (reassignWQReasonsProvider == null) {
		    reassignWQReasonsProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{ReassignWQReasonsProvider}");
		}
	
	    resolveDataBinding(REASSIGNWQREASONSPROVIDER_PROPERTY_BINDINGS, reassignWQReasonsProvider, "reassignWQReasonsProvider", false, false);
		return reassignWQReasonsProvider;
	}


	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getReassignUserReasonsProvider()  {
		if (reassignUserReasonsProvider == null) {
		    reassignUserReasonsProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{ReassignUserReasonsProvider}");
		}
	
	    resolveDataBinding(REASSIGNUSERREASONSPROVIDER_PROPERTY_BINDINGS, reassignUserReasonsProvider, "reassignUserReasonsProvider", false, false);
		return reassignUserReasonsProvider;
	}


	public java.lang.Boolean getRenderPage()  {
		
		return renderPage;
	}


	public void setRenderPage(java.lang.Boolean renderPage)  {
		this.renderPage = renderPage;
	}


	public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.isapplicationnew_wsd.IsApplicationNew_WSC getIsApplicationNew()  {
		if (isApplicationNew == null) {
		    isApplicationNew = (caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.isapplicationnew_wsd.IsApplicationNew_WSC)resolveExpression("#{IsApplicationNew}");
		}
	
	    resolveDataBinding(ISAPPLICATIONNEW_PROPERTY_BINDINGS, isApplicationNew, "isApplicationNew", false, false);
		return isApplicationNew;
	}


	public void returnToInbox() {
		this.auditTaskWorkFlow("RETURNED");
		this.submitTask();
		this.setSessionAttributes(); // enables search page refreshes
		this.setKeepLinkAttributes();
		this.cancelView();
		
	}

	public void setSessionAttributes() {
		IContext context;
		try {
			context = ContextFactory.acquireContext(false);
			context.setAttribute("requestSourceAtt", "STUDENTTASKVIEW", IContext.SCOPE_SESSION);
			
		} catch (PortalException e) {
			log(e);
		}
	}
	
	public void setKeepLinkAttributes() {
		IContext context;
		try {
			context = ContextFactory.acquireContext(false);
			context.setAttribute("rowID", "", IContext.SCOPE_SESSION);
			
		} catch (PortalException e) {
			log(e);
		}
	}

	/**
	 * Action method
	 * This method allows a user to request the task be reassigned to another queue or user
	 */
	public void routeTo() {
		String routeTo = this.getRouteTo();
		if(routeTo.equalsIgnoreCase("TL")) {
			this.routeToTL();
		} else if(routeTo.equalsIgnoreCase("WQ")) {
			this.routeToWorkQ();
		} else if(routeTo.equalsIgnoreCase("OWQ")) {
			this.routeToOriginalWorkQ();
		} else if(routeTo.equalsIgnoreCase("U")) {
			this.routeToUser();
		} else if(routeTo.equalsIgnoreCase("WQS")) {
			this.updateRouteToWorkQueue();
		} else {
			log("Invalid Route To destination for task by user " + this.getFacesContext().getExternalContext().getUserPrincipal().getName());
		}
	}
	
	/**
	 * This method performs the tasks required to route a task to the appropriate team leader queue
	 */
	private void routeToTL() {
		//Call the reassign to TL queue service
		this.getReassignToTLQ().getParameters().getReassignToTLQ().setTaskID(this.getStudentTaskV21().getTaskID());
		this.getReassignToTLQ().getParameters().getReassignToTLQ().setWorkQueue(this.getStudentTaskV21().getTaskData().getTask_Data().getWorkQueue());
		this.getReassignToTLQ().refresh();
		if(this.getReassignToTLQ().getResult().getError_boolean()!=null&&!this.getReassignToTLQ().getResult().getError_boolean().equals("true")) {
			this.refreshTask();
			this.getStudentTaskV21().getTaskData().getTask_Data().setRouteTo("Team Leader Queue");
			this.getStudentTaskV21().getTaskData().getTask_Data().setRouteFrom(this.getFacesContext().getExternalContext().getUserPrincipal().getName());
			this.getStudentTaskV21().getTaskData().getTask_Data().setRoutingReasonStandard(this.getRouteToRequest().getRouteToTLQReason());
			this.updateReleaseToOthers();
			this.auditTaskWorkFlow("REASSIGNED");
			this.getStudentTaskV21().applyChanges();
			this.getStudentTaskV21().unacceptTask();
			this.cancelView();
		} else {
			//Display the error dialog and cancel changes to task data
			String errorDialogScript = "Event.waitUntilLoaded(function(){showReassignTLQueueErrorDialog();});";
			this.getControl().setErrorDialogScript(errorDialogScript);			
		}		
	}
	
	/**
	 * This method performs the tasks required to route a task to the appropriate work queue
	 */
	private void routeToWorkQ() {
		this.getReassignToWorkQ().getParameters().getReassignToWorkQ().setTaskID(this.getStudentTaskV21().getTaskID());
		this.getReassignToWorkQ().getParameters().getReassignToWorkQ().setTaskType(this.getTaskAttributes().getTaskType());
		this.getReassignToWorkQ().getParameters().getReassignToWorkQ().setWorkQueueOrRole(this.getRouteToRequest().getRouteTo());
		this.getReassignToWorkQ().refresh();

		if(this.getReassignToWorkQ().getResult().getError_boolean()!=null&&!this.getReassignToWorkQ().getResult().getError_boolean().equals("true")) {
			this.refreshTask();
			this.getStudentTaskV21().getTaskData().getTask_Data().setRouteTo(this.getRouteToRequest().getRouteTo() + " Work Queue");
			this.getStudentTaskV21().getTaskData().getTask_Data().setRouteFrom(this.getFacesContext().getExternalContext().getUserPrincipal().getName());
			this.getStudentTaskV21().getTaskData().getTask_Data().setRoutingReasonStandard(this.getRouteToRequest().getRouteToWQReason());
			this.updateRouteToWorkQueue();
			if(this.getTaskAttributes().getStudentTaskHelper().isCaseworkWorkQueue(this.getRouteToRequest().getRouteTo())) {
				this.getStudentTaskV21().getTaskData().getTask_Data().setIsAssignedToNonCaseworkRole("false");			
				this.removeQARelationshipDetails();			
			} else {
				this.recordQARelationship();					
				this.updateReleaseToOthers();
				this.getStudentTaskV21().getTaskData().getTask_Data().setIsAssignedToNonCaseworkRole("true");
			}
			this.auditTaskWorkFlow("REASSIGNED");
			this.getStudentTaskV21().applyChanges();
			this.getStudentTaskV21().unacceptTask();
			this.cancelView();
		} else {
			//Display the error dialog and cancel changes to task data
			String errorDialogScript = "Event.waitUntilLoaded(function(){showReassignWorkQueueErrorDialog();});";
			this.getControl().setErrorDialogScript(errorDialogScript);			
		}		
	}

	/**
	 * This method performs the tasks required to route a task  back to the appropriate work queue
	 */
	private void routeToOriginalWorkQ() {
		String workQueue = this.getStudentTaskV21().getTaskData().getTask_Data().getWorkQueue();
		this.getReassignToWorkQ().getParameters().getReassignToWorkQ().setTaskID(this.getStudentTaskV21().getTaskID());
		this.getReassignToWorkQ().getParameters().getReassignToWorkQ().setTaskType(this.getTaskAttributes().getTaskType());
		this.getReassignToWorkQ().getParameters().getReassignToWorkQ().setWorkQueueOrRole(workQueue);
		this.getReassignToWorkQ().refresh();

		if(this.getReassignToWorkQ().getResult().getError_boolean()!=null&&!this.getReassignToWorkQ().getResult().getError_boolean().equals("true")) {
			this.refreshTask();
			this.getStudentTaskV21().getTaskData().getTask_Data().setRouteTo(workQueue+" Work Queue (original work queue)");
			this.getStudentTaskV21().getTaskData().getTask_Data().setRouteFrom(this.getFacesContext().getExternalContext().getUserPrincipal().getName());
			this.getStudentTaskV21().getTaskData().getTask_Data().setRoutingReasonStandard("The work item was released back to the casework work queue by non-casework user.");
			this.reinstateQARelationship();			
			this.updateReleaseToOthers();
			this.getStudentTaskV21().getTaskData().getTask_Data().setIsAssignedToNonCaseworkRole("false");
			this.auditTaskWorkFlow("REASSIGNED");
			this.getStudentTaskV21().applyChanges();
			this.getStudentTaskV21().unacceptTask();
			this.cancelView();
		} else {
			//Display the error dialog			
			String errorDialogScript = "Event.waitUntilLoaded(function(){showReassignWorkQueueErrorDialog();});";
			this.getControl().setErrorDialogScript(errorDialogScript);			
		}		
	}

	/**
	 * This method performs the tasks required to route a task to another user
	 */
	private void routeToUser() {
		this.getReassignToUser().getParameters().getReassignToUser().setTaskID(this.getStudentTaskV21().getTaskID());
		this.getReassignToUser().getParameters().getReassignToUser().setUserID(this.getStudentTaskV21().getTaskData().getTask_Data().getRouteFrom());
		this.getReassignToUser().refresh();

		if(this.getReassignToUser().getResult().getError_boolean()!=null&&!this.getReassignToUser().getResult().getError_boolean().equals("true")) {
			this.refreshTask();
			this.getStudentTaskV21().getTaskData().getTask_Data().setRouteTo(this.getStudentTaskV21().getTaskData().getTask_Data().getRouteFrom());
			this.getStudentTaskV21().getTaskData().getTask_Data().setRouteFrom(this.getFacesContext().getExternalContext().getUserPrincipal().getName());
			this.getStudentTaskV21().getTaskData().getTask_Data().setRoutingReasonStandard(this.getRouteToRequest().getRouteToUserReason());

			if(!this.getTaskAttributes().getIsAssignedToNonCaseworkRole()) {
				ArrayList<String> users = new ArrayList<String>();
				users.add(this.getFacesContext().getExternalContext().getUserPrincipal().getName());
				users.add(this.getStudentTaskV21().getTaskData().getTask_Data().getRouteFrom());		
				if(this.getTaskAttributes().getStudentTaskHelper().isUsersInWorkQueueCaseworkRole(this.getStudentTaskV21().getTaskData().getTask_Data().getWorkQueue(), users)) {
					this.updateReleaseToOthers();
					this.getStudentTaskV21().getTaskData().getTask_Data().setIsAssignedToNonCaseworkRole("false");							
				} else if(!this.getTaskAttributes().getStudentTaskHelper().isNamedUserInRole(this.getStudentTaskV21().getTaskData().getTask_Data().getRouteFrom(), "STEPSCWRole")) {
					this.recordQARelationship();
					this.updateReleaseToOthers();
					this.getStudentTaskV21().getTaskData().getTask_Data().setIsAssignedToNonCaseworkRole("true");						
				} else {
					this.setWorkQueueFromCaseworkRoleMembership(this.getStudentTaskV21().getTaskData().getTask_Data().getRouteFrom());						
					this.removeQARelationshipDetails();						
					this.getStudentTaskV21().getTaskData().getTask_Data().setIsAssignedToNonCaseworkRole("false");
				}
			} else if(this.getTaskAttributes().getStudentTaskHelper().isNamedUserInRole(this.getStudentTaskV21().getTaskData().getTask_Data().getRouteFrom(), "STEPSCWRole")) {
				this.setWorkQueueFromCaseworkRoleMembership(this.getStudentTaskV21().getTaskData().getTask_Data().getRouteFrom());					
				this.updateReleaseToOthers();
				this.reinstateQARelationship();
				this.getStudentTaskV21().getTaskData().getTask_Data().setIsAssignedToNonCaseworkRole("false");
			} else {
				this.updateReleaseToOthers();
				this.getStudentTaskV21().getTaskData().getTask_Data().setIsAssignedToNonCaseworkRole("true");
			}
			this.auditTaskWorkFlow("REASSIGNED");
			this.getStudentTaskV21().applyChanges();
			this.getStudentTaskV21().unacceptTask();
			this.cancelView(); 
		} else {
			String errorDialogScript = "Event.waitUntilLoaded(function(){showReassignUserErrorDialog();});"; 
			this.getControl().setErrorDialogScript(errorDialogScript);			
		}
	}
	
	/**
	 * When reassigning a task to a another work queue if the user has chosen to reassign to caseworker
	 * work queue we need to update the task data to reflect this so that subsequent reassignments
	 * are also reassigned to the same work queue
	 */
	private void updateRouteToWorkQueue() {
		String routeTo = this.getRouteToRequest().getRouteTo();
		if(routeTo!=null&&!routeTo.equals("")) {
			if(this.getTaskAttributes().getStudentTaskHelper().isCaseworkWorkQueue(routeTo)) {
				this.getStudentTaskV21().getTaskData().getTask_Data().setWorkQueue(routeTo);	    		
			}
		}
	}
	
	/**
	 * This method performs the actions required to release a task to other users
	 */
	private void updateReleaseToOthers() {
		String taskFamily = this.getTaskAttributes().getTaskFamily();
		if(taskFamily != null && taskFamily.equalsIgnoreCase("QA")) {
			//This is a QA task therefore we need to set Status to 'In QA' when it is released
			//and set the qaID task data to system
			this.getStudentTaskV21().getTaskData().getTask_Data().setStatus("In QA");
			this.getStudentTaskV21().getTaskData().getTask_Data().setQaID("system");	 
		} else {
			//This is CASEWORK task therefore we need to set the Status appropriately
			//when it is released and set the userID task data to system
			if(this.getTaskAttributes().getIsInQA()) {
				this.getStudentTaskV21().getTaskData().getTask_Data().setStatus("In QA");	    		
			} else {
				this.getStudentTaskV21().getTaskData().getTask_Data().setStatus("Available");	    		
			}
			this.getStudentTaskV21().getTaskData().getTask_Data().setUserID("system");	    	
		}
		
	}

	/**
	 * This method removes all previous details of a user and QA users details and sets the status of the task accordingly
	 */
	private void removeQARelationshipDetails() {
		String taskFamily = this.getTaskAttributes().getTaskFamily();
		if (taskFamily != null && taskFamily.equalsIgnoreCase("QA")) {
			// This is a QA task therefore we need to set Status to 'In QA' when
			// it is released
			this.getStudentTaskV21().getTaskData().getTask_Data().setStatus("In QA");
		} else if (taskFamily != null && taskFamily.equalsIgnoreCase("CASEWORK")) {
			// If it's a casework task set status accordingly
			if (this.getTaskAttributes().getIsInQA()) {
				this.getStudentTaskV21().getTaskData().getTask_Data().setStatus("In QA");
			} else {
				this.getStudentTaskV21().getTaskData().getTask_Data().setStatus("Available");
			}
		}
		this.getStudentTaskV21().getTaskData().getTask_Data().setQaID("system");
		this.getStudentTaskV21().getTaskData().getTask_Data().setUserID("system");
	}

	/**
	 * A helper method to record the QA relationship when assigning to a non-caseworker role
	 */
	private void recordQARelationship() {
		String qaID = this.getStudentTaskV21().getTaskData().getTask_Data().getQaID();
		String userID = this.getStudentTaskV21().getTaskData().getTask_Data().getUserID();
		if (qaID != null && qaID.length() > 0) {
			// Save the qaID if this is a QA task as this will be overwritten
			// when the task is accepted after reassignment
			this.getStudentTaskV21().getTaskData().getTask_Data().setPreviousQAID(qaID.toLowerCase());
		}
		if (userID != null && userID.length() > 0) {
			// Save the userID if this is a CASEWORK task as this will be
			// overwritten when the task is accepted after reassignment
			this.getStudentTaskV21().getTaskData().getTask_Data().setPreviousUserID(userID.toLowerCase());
		}
	}
	
	/**
	 * A helper method to reinstate the QA relationship when assigning to a non-caseworker role	
	 */
	private void reinstateQARelationship() {
		this.getStudentTaskV21().getTaskData().getTask_Data().setUserID(this.getStudentTaskV21().getTaskData().getTask_Data().getPreviousUserID());
		this.getStudentTaskV21().getTaskData().getTask_Data().setPreviousUserID("");
		this.getStudentTaskV21().getTaskData().getTask_Data().setQaID(this.getStudentTaskV21().getTaskData().getTask_Data().getPreviousQAID());
		this.getStudentTaskV21().getTaskData().getTask_Data().setPreviousQAID("");
	}

	/**
	 * Assigns a tasks work queue from the caseworkers role membership
	 * @param aAssignToUser
	 */
	private void setWorkQueueFromCaseworkRoleMembership(String aAssignToUser) {
		ArrayList<String[]> caseworkWorkQueueAndRoles = this.getTaskAttributes().getStudentTaskHelper().getCaseworkWorkQueueAndRoleMappings();
		for(String [] caseworkWorkQueueAndRoleArrayMapping : caseworkWorkQueueAndRoles) {
			if(this.getTaskAttributes().getStudentTaskHelper().isNamedUserInRole(aAssignToUser, caseworkWorkQueueAndRoleArrayMapping[1].toString())) {
				this.getStudentTaskV21().getTaskData().getTask_Data().setWorkQueue(caseworkWorkQueueAndRoleArrayMapping[0]);
			}
		}		
	}


	/**
	 * Action method
	 * This method forces the task engine to refresh the task data
	 */
	public void refreshTask() {
	    getStudentTaskV21().refresh();
	    try {
	    	// This method sets the task id preference for StudentTaskV2RelatedTasksView - do not remove
			this.getStudentTaskV2View().setTaskID(getStudentTaskV21().getTaskID());
		} catch (Exception e) {
			log(e);
		}
	    
	}

	/**
	 * Action method
	 * This method allows users to return a task to the work flow without their task acceptance
	 */
	public void releaseToOthers() {
	    this.releaseToOthersOrPend(false);
	    
	}

	/**
	 * Action method
	 * This method changes the tasks task type on request of user
	 */
	public void requestChangeTaskType() {
		String taskType = this.getTaskType();
		this.updateWorkQueues(taskType);
	    
	}

	/**
	 * Action method
	 * This method handles change of work item type from DSACORRESPONDENCE to STUDENTCORRESPONDENCE and visa-versa
	 * and NMSBAPPLICATION and STUDENTAPPLICATION and visa-versa
	 */
	public void changeTaskType() {
		this.refreshTask();
		this.updateReassignToWorkQueueParameters();	    
		this.getReassignToWorkQ().refresh();
		String reassignmentErrorBoolean = this.getReassignToWorkQ().getResult().getError_boolean();	    
		if (reassignmentErrorBoolean != null && !reassignmentErrorBoolean.equals("true")) {
			// Refresh the task
			refreshTask();
			this.updateTaskData();
			this.removeQARelationshipDetails();
			this.auditTaskWorkFlow("REASSIGNED:CHANGED WORK ITEM TYPE");
			this.getStudentTaskV21().applyChanges();
			this.getStudentTaskV21().unacceptTask();
			this.cancelView();
		} else {
			String errorDialogScript = "Event.waitUntilLoaded(function(){showChangeTaskTypeErrorDialog();});";
			this.getControl().setErrorDialogScript(errorDialogScript);
		}
	    
	}

	/**
	 * Action method
	 * This method allows a user to Pend a task
	 * @return
	 */
	public void pend() {
	    this.releaseToOthersOrPend(true);
	    
	}

	/**
	 * Action method
	 * This method allows a QA user to Pass a QA task
	 */
	public void pass() {
		this.refreshTask();
		this.updateQACount();
		this.getStudentTaskV21().getTaskData().getTask_Data().setStatus("Complete");
		this.getStudentTaskV21().getTaskData().getTask_Data().setReturnCaseWork("false");
		this.resetRouting();
		this.auditTaskWorkFlow("QA:PASSED");
		this.submitTask();
		this.setSessionAttributes();
		this.completeTask();
	    
	}

	/**
	 * Action method
	 * This method allows a QA user to Fail a QA task
	 */
	public void fail() {
		String action = this.getFailAction();
		String auditTaskWorkFlowEntry = "";
		String returnCaseWork = "";
		this.refreshTask();
		this.getStudentTaskV21().getTaskData().getTask_Data().setStatus("Complete");

		if(action.equalsIgnoreCase("RETURN")) {
			auditTaskWorkFlowEntry = "QA:FAILED AND RETURNED";
			returnCaseWork = "true";
		} else if(action.equalsIgnoreCase("PROGRESS")) {
			this.updateQAFailedRecorded();
			this.updateQACount();
			auditTaskWorkFlowEntry = "QA:FAILED AND PROGRESSED";
			returnCaseWork = "false";
		}
		this.getStudentTaskV21().getTaskData().getTask_Data().setReturnCaseWork(returnCaseWork);
		this.resetRouting();
		this.auditTaskWorkFlow(auditTaskWorkFlowEntry);
		if(action.equalsIgnoreCase("RETURN")) {
			this.getStudentTaskV21().applyChanges();
		} else if(action.equalsIgnoreCase("PROGRESS")) {
			this.submitTask();
		}
		this.completeTask();
	    
	}
	
	/**
	 * This method invokes the service that increments a users failed QAs
	 */
	private void updateQAFailedRecorded() {
		String qaFailRecorded = this.getStudentTaskV21().getTaskData().getTask_Data().getQaFailRecorded();
		if(qaFailRecorded==null||(qaFailRecorded!=null&&!qaFailRecorded.equalsIgnoreCase("true"))) {
			this.getIncrementFailedQA().getParameters().getIncFailedQA().setUserID(this.getStudentTaskV21().getTaskData().getTask_Data().getUserID());
			this.getIncrementFailedQA().refresh();
		}
	}


	/**
	 * Action method
	 * This method updates the work queues available to a task depending on their type
	 */
	public void determineWorkQueues() {
		this.updateWorkQueues(this.getStudentTaskV21().getTaskData().getTask_Data().getTaskType());
	    
	}

	/**
	 * Action method
	 * This method allows a user to cancel a request of Pending or Routing To
	 */
	public void cancelRequest() {
		String cancelRequest = this.getCancelRequest();
		if(cancelRequest.equalsIgnoreCase("PEND")) {
			this.getPendRequest().release();
		} else if(cancelRequest.equalsIgnoreCase("ROUTETO")) {
			this.getRouteToRequest().release();
		}
	    
	}

	/**
	 * Action method
	 * This method allows a user to Complete a task
	 * @throws Throwable 
	 */
	public void complete() throws Exception {
		this.refreshTask();
		if("completed".equalsIgnoreCase(this.getStudentTaskV21().getTaskInfo().getStatus()) || "Complete".equalsIgnoreCase(this.getStudentTaskV21().getTaskInfo().getStatus())){
			String url = this.getStudentTaskV2View().getFinishUrl();
			if (url != null && url.length() > 0) {
				this.getFacesContext().getExternalContext().redirect(url);
				//releaseToOthersOrPend(false);
			} else {
				getFacesContext().getExternalContext().redirect("/user.current.start.page");
				this.setSessionAttributes();
			}
		}
		else{
			// StEPSDefect 352 
			// The validation in the Javascript should have already prevented this scenario from occurring but there appears to be an undetermined set of circumstances that leads to this logic being executed.
			// Therefore a further check is being added here to ensure that application with status of 'NEW' is not set to 'Complete'.			
			this.getIsApplicationNew().refresh();
			String taskTypeValue = "";
			if (this.getStudentTaskV21().getTaskData().getTask_Data().getTaskType() != null) {
				taskTypeValue = this.getStudentTaskV21().getTaskData().getTask_Data().getTaskType().toString();
			}			
			log("Task Type is: " + taskTypeValue);
			
			if(this.getIsApplicationNew().getResult().getApplicationNew() == false || taskTypeValue.trim().equalsIgnoreCase("STUDENTENQUIRY")) {
				log("Setting task to complete");
				this.getStudentTaskV21().getTaskData().getTask_Data().setStatus("Complete");
				this.resetRouting();
				this.auditTaskWorkFlow("COMPLETED");
				this.submitTask();
				this.auditEmployeeActivity(this.getTaskAttributes().getTaskType(), this.getStudentTaskV21().getTaskData().getTask_Data().getWorkQueue());
				this.setSessionAttributes();
				this.completeTask();
				
			} else {
				String url = this.getStudentTaskV2View().getFinishUrl(); 
				if (url != null && url.length() > 0) {
					this.getFacesContext().getExternalContext().redirect(url);
					this.setSessionAttributes();

				} else {
					getFacesContext().getExternalContext().redirect("/user.current.start.page");
				}
			}				
		}
	}


	public void checkApplication() {
		getIsApplicationNew().refresh();
		//this.getReqCompleteHidden().setValue(true);
	    
	}
	
	/**
	 * This method is used to record all audit events regarding task:
	 *(a)release,
	 *(b)pending,
	 *(c)completion,
	 *(d)reassignment and changing correspondence type,
	 *(e)QA actions,
	 *(f)return,
	 *(g)viewing and
	 *(h)acceptance
	 *
	 * @param workFlowActionType
	 */
	private void auditTaskWorkFlow(String workFlowActionType) {
		//We want to record when a task has been manipulated by a user so caseworkers cannot cherry pick.
		STEPS_UI_Student_Task_Docs_TaskWorkFlowHistory taskWorkFlowHistoryItem = createTaskWorkFlowHistoryItem(workFlowActionType);

		//For reassignment and QA actions set the recipient or the caseworker id
		if(workFlowActionType != null && workFlowActionType.indexOf("REASSIGNED") > -1) {
			taskWorkFlowHistoryItem.setClient(this.getStudentTaskV21().getTaskData().getTask_Data().getRouteTo());
		} else if(workFlowActionType != null && workFlowActionType.indexOf("QA") != -1) {
			taskWorkFlowHistoryItem.setClient(this.getStudentTaskV21().getTaskData().getTask_Data().getUserID());
		}

		//Get the existing array of documents from the task data
		STEPS_UI_Student_Task_Docs_TaskWorkFlowHistory [] taskWorkFlowArray = this.getStudentTaskV21().getTaskData().getTask_Data().getTaskWorkFlowHistory();

		//Copy the array into a new one which is one larger and add the current release event
		STEPS_UI_Student_Task_Docs_TaskWorkFlowHistory [] increasedTaskWorkFlowArray;
		if(taskWorkFlowArray!=null) {
			increasedTaskWorkFlowArray = new STEPS_UI_Student_Task_Docs_TaskWorkFlowHistory [taskWorkFlowArray.length+1];
			System.arraycopy(taskWorkFlowArray, 0, increasedTaskWorkFlowArray, 0, taskWorkFlowArray.length);
			increasedTaskWorkFlowArray[taskWorkFlowArray.length] = taskWorkFlowHistoryItem;
		} else {
			increasedTaskWorkFlowArray = new STEPS_UI_Student_Task_Docs_TaskWorkFlowHistory [1];
			increasedTaskWorkFlowArray[0] = taskWorkFlowHistoryItem;
		}

		//Set the task data with the new array
		this.getStudentTaskV21().getTaskData().getTask_Data().setTaskWorkFlowHistory(increasedTaskWorkFlowArray);			
	}
	
	
	/**
	 * Get passed control parameter from current request
	 * @return routeTo
	 */
	private String getRouteTo() {
		return PortalServlet.getCurrentRequest().getParameter("routeTo");
	}
	
	/**
	 * Get passed control parameter from current request
	 * @return taskType
	 */
	private String getTaskType() {
		return PortalServlet.getCurrentRequest().getParameter("taskType");
	}
	
	/**
	 * Get passed control parameter from current request
	 * @return failAction
	 */
	private String getFailAction() {
		return PortalServlet.getCurrentRequest().getParameter("failAction");
	}

	/**
	 * Get passed control parameter from current request
	 * @return cancelRequest
	 */
	private String getCancelRequest() {
		return PortalServlet.getCurrentRequest().getParameter("cancelRequest");
	}

	
	/**
	 * This method handles the Release To Others or Pend of a task which are very similar functions
	 * @param isPendRequest
	 * @return OUTCOME_OK
	 */
	private void releaseToOthersOrPend(boolean isPendRequest) {
		this.refreshTask();
		//If the task is assigned to a specific user rather than a role releasing the task by un-accepting it
		//will not make it available to others.  In this case we need to assign it back to the appropriate role
		//by examining role membership and updating the assignedToList
		try {
			if(this.getTaskAttributes().getStudentTaskHelper().isAssignedToCurrentUserOnly(this.getStudentTaskV21().getTaskInfo().getAssignedToList())) {
				this.assignToUsersRole();
			} else {
				// Defect 358 - Task assigned to role therefore do not remove link on Search page
				this.setKeepLinkAttributes();
			}
		} catch(Exception ex) {
			log(ex.toString());				
		}

		//Amend QA relationship and change status
		this.updateReleaseToOthers();
		//If this is a Pend request the call the pendSetter method and audit the event
		if(isPendRequest) {
			this.updatePendDetails();
			this.auditTaskWorkFlow("PENDED");
		} else {
			//Audit the event
			this.auditTaskWorkFlow("RELEASED");			
		}
		//Remove any existing reassignment relationship
		this.resetRouting();
		this.setKeepLinkAttributes();
		this.getStudentTaskV21().applyChanges();
		this.getStudentTaskV21().unacceptTask();
		this.cancelView();
	}
	
	/**
	 * This method assigns the task to the role the current user is a member of
	 * @throws Exception
	 */
	private void assignToUsersRole() throws Exception {
		String user = this.getFacesContext().getExternalContext().getUserPrincipal().getName();
		ArrayList<String> roleNamesArrayList = this.getTaskAttributes().getStudentTaskHelper().getAllTaskRelevantRoleNames();
		for(String roleName : roleNamesArrayList) {
			if(this.getTaskAttributes().getStudentTaskHelper().isNamedUserInRole(user, roleName)) {
				String [] roleArray = new String [] {roleName};
				this.getStudentTaskV21().getTaskInfo().setAssignedToList(roleArray);
			}
		}
	}

	/**
	 * This method updates the Task_Datas pend details
	 */
	private void updatePendDetails() {
		// Set the status, date due and sortable date due task data to the pend reason and date selected
		this.getStudentTaskV21().getTaskData().getTask_Data().setStatus(this.getPendRequest().getPendStatus());
		StringTokenizer st = new StringTokenizer(this.getPendRequest().getDueDate(),"/");
		String sortableDateDue = "";
		while(st.hasMoreTokens()) {
			String tokenValue = st.nextToken();
			if(tokenValue.length() == 1) {
				tokenValue = "0" + tokenValue;
			}
			sortableDateDue = tokenValue + sortableDateDue;
		}
		this.getStudentTaskV21().getTaskData().getTask_Data().setDateDue(this.getPendRequest().getDueDate());    	
		this.getStudentTaskV21().getTaskData().getTask_Data().setSortableDateDue(sortableDateDue);
	}


	
	/**
	 * This method returns the valid choices for assigning work queues depending on task type. Note that the options for DSA and NMSB are currently unused in the portlet.
	 * This can be amended at a later date as the getWorkQueues service contains the relevant choices, they just aren't used.
	 * @param taskType
	 */
	private void updateWorkQueues(String taskType) {
		this.getGetWorkQueues().getParameters().getGetWorkQs().setTaskType(taskType);
		this.getGetWorkQueues().refresh();
		this.getGetWorkQueues().getParameters().getGetWorkQs().setTaskType("");
	}

	/**
	 * This method updates the parameters of the ReassignToWorkQueue service depending on the type of task
	 */
	private void updateReassignToWorkQueueParameters() {
		if(this.getTaskAttributes().getIsDSATask() && this.getTaskAttributes().getIsCorrespondenceTask()) { //This is a DSACORRESPONDENCE to STUDENTCORRESPONDENCE change
			//Set the taskType and workQueueOrRole input to the reassignToWorkQ WSC
			this.getReassignToWorkQ().getParameters().getReassignToWorkQ().setTaskType("STUDENTCORRESPONDENCE");
			this.getReassignToWorkQ().getParameters().getReassignToWorkQ().setWorkQueueOrRole(this.getRouteToRequest().getChangeTaskTypeRouteTo());
			
		} else if(!this.getTaskAttributes().getIsDSATask() && this.getTaskAttributes().getIsCorrespondenceTask()) { //This is a STUDENTCORRESPONDENCE to DSACORRESPONDENCE change
			//Set the taskType and workQueueOrRole input to the reassignToWorkQ WSC
			this.getReassignToWorkQ().getParameters().getReassignToWorkQ().setTaskType("DSACORRESPONDENCE"); 
			this.getReassignToWorkQ().getParameters().getReassignToWorkQ().setWorkQueueOrRole("DSA");
			
		} else if(this.getTaskAttributes().getIsNMSBTask() && this.getTaskAttributes().getIsApplicationTask()) { //This is a NMSBAPPLICATION to STUDENTAPPLICATION change
			//Set the taskType and workQueueOrRole input to the reassignToWorkQ WSC
			this.getReassignToWorkQ().getParameters().getReassignToWorkQ().setTaskType("STUDENTAPPLICATION"); 
			this.getReassignToWorkQ().getParameters().getReassignToWorkQ().setWorkQueueOrRole(this.getRouteToRequest().getChangeTaskTypeRouteTo());
			
		} else if(!this.getTaskAttributes().getIsNMSBTask() && this.getTaskAttributes().getIsApplicationTask()) { //This is a STUDENTAPPLICATION to NMSBAPPLICATION change
			//Set the taskType and workQueueOrRole input to the reassignToWorkQ WSC
			this.getReassignToWorkQ().getParameters().getReassignToWorkQ().setTaskType("STUDENTAPPLICATIONNMSB"); 
			this.getReassignToWorkQ().getParameters().getReassignToWorkQ().setWorkQueueOrRole("NMSB"); 
		}
		this.getReassignToWorkQ().getParameters().getReassignToWorkQ().setTaskID(this.getStudentTaskV21().getTaskID());
	}

	/**
	 * This method updates various parts of the task data depending on the type of task 
	 */
	private void updateTaskData() {
		//Set routeFrom task data
		this.getStudentTaskV21().getTaskData().getTask_Data().setRouteFrom(this.getFacesContext().getExternalContext().getUserPrincipal().getName());

		//If this is a DSA related Correspondence task we need to assign to the work queue selected on dropdown and change
		//taskType to STUDENTCORRESPONDENCE
		if(this.getTaskAttributes().getIsDSATask() && this.getTaskAttributes().getIsCorrespondenceTask()) {
			//Set routingReasonStandard task data
			this.getStudentTaskV21().getTaskData().getTask_Data().setRoutingReasonStandard("The Correspondence work item type was changed to Student Correspondence.");
			//Set workQueue task data to that chosen in the dropdown
			this.updateTaskTypeWorkQueue();
			//Set routeTo task data
			this.getStudentTaskV21().getTaskData().getTask_Data().setRouteTo(this.getRouteToRequest().getChangeTaskTypeRouteTo()+" Work Queue");
			//Set the taskType and taskTypeDisplayLabel task data
			this.getStudentTaskV21().getTaskData().getTask_Data().setTaskType("STUDENTCORRESPONDENCE");
			this.getStudentTaskV21().getTaskData().getTask_Data().setTaskTypeDisplayLabel("Student Correspondence");
			
		} else if(!this.getTaskAttributes().getIsDSATask() && this.getTaskAttributes().getIsCorrespondenceTask()){ //If this is non-DSA related Correspondence task we need to assign to the DSA work queue and change taskType to DSACORRESPONDENCE
			//Set routingReasonStandard task data
			this.getStudentTaskV21().getTaskData().getTask_Data().setRoutingReasonStandard("The Correspondence work item type was changed to DSA Correspondence.");
			//Set routeTo task data
			this.getStudentTaskV21().getTaskData().getTask_Data().setRouteTo("DSA Work Queue");
			//Set workQueue task data so subsequent reassignments go to the same queue
			this.getStudentTaskV21().getTaskData().getTask_Data().setWorkQueue("DSA");
			//Set taskType, taskTypeDisplayLabel, category and categoryDisplayLabel task data 
			this.getStudentTaskV21().getTaskData().getTask_Data().setTaskType("DSACORRESPONDENCE");
			this.getStudentTaskV21().getTaskData().getTask_Data().setTaskTypeDisplayLabel("DSA Correspondence");
			
		} else if(this.getTaskAttributes().getIsNMSBTask() && this.getTaskAttributes().getIsApplicationTask()){ //This is an NMSBAPPLICATION to STUDENTAPPLICATION change
			//Set routingReasonStandard task data
			this.getStudentTaskV21().getTaskData().getTask_Data().setRoutingReasonStandard("The Application work item type was changed to Student Application.");
			//Set workQueue task data to that chosen in the dropdown
			this.updateTaskTypeWorkQueue();
			//Set routeTo task data
			this.getStudentTaskV21().getTaskData().getTask_Data().setRouteTo(this.getRouteToRequest().getChangeTaskTypeRouteTo()+" Work Queue");
			//Set taskType, taskTypeDisplayLabel, category and categoryDisplayLabel task data 
			this.getStudentTaskV21().getTaskData().getTask_Data().setTaskType("STUDENTAPPLICATION");
			this.getStudentTaskV21().getTaskData().getTask_Data().setTaskTypeDisplayLabel("Student Application");
			
		} else if(!this.getTaskAttributes().getIsNMSBTask() && this.getTaskAttributes().getIsApplicationTask()) { //This is an STUDENTAPPLICATION to NMSBAPPLICATION change
			//Set routingReasonStandard task data
			this.getStudentTaskV21().getTaskData().getTask_Data().setRoutingReasonStandard("The Application work item type was changed to NMSB Application.");
			//Set routeTo task data
			this.getStudentTaskV21().getTaskData().getTask_Data().setRouteTo("NMSB Work Queue");
			//Set workQueue task data so subsequent reassignments go to the same queue
			this.getStudentTaskV21().getTaskData().getTask_Data().setWorkQueue("NMSB");
			//Set taskType, taskTypeDisplayLabel, category and categoryDisplayLabel task data 
			this.getStudentTaskV21().getTaskData().getTask_Data().setTaskType("STUDENTAPPLICATIONNMSB");
			this.getStudentTaskV21().getTaskData().getTask_Data().setTaskTypeDisplayLabel("Student Application NMSB");
		}		    
		this.getStudentTaskV21().getTaskData().getTask_Data().setCategory("NOCATEGORY");
		this.getStudentTaskV21().getTaskData().getTask_Data().setCategoryDisplayLabel("Uncategorised");    		    
		this.getStudentTaskV21().getTaskData().getTask_Data().setIsAssignedToNonCaseworkRole("false");
	}

	/**
	 * This method increments a Students QA count
	 */
	private void updateQACount() {
		this.getGetQACount().getParameters().getGetQACount().setStudRefNo(this.getStudentTaskV21().getTaskData().getStudent_Data().getStudRefNum());
		this.getGetQACount().refresh();
		if (this.getGetQACount().getResult().getError_boolean().equalsIgnoreCase("false")) {
			int qaCount = Integer.parseInt(this.getGetQACount().getResult().getQaCount());
			if(qaCount != 0) {
				qaCount--;
				this.getSetQACount().getParameters().getSetQACount().setQaCount(Integer.toString(qaCount));
				this.getSetQACount().getParameters().getSetQACount().setStudRefNo(this.getStudentTaskV21().getTaskData().getStudent_Data().getStudRefNum());
				this.getSetQACount().refresh();
				if(this.getSetQACount().getResult().getError_boolean().equalsIgnoreCase("true")) {
					log(this.getSetQACount().getResult().getError_text());
				}
			}
		} else {
			log("Error updating QA Count for student " + this.getStudentTaskV21().getTaskData().getStudent_Data().getStudRefNum() + " : " + this.getGetQACount().getResult().getError_text());
		}
	}

	/**
	 * Clear route to, route from and routing reason related task data.  This is required so that
	 * if a task is completed the reassignment relationship does not persist in the pipeline of the BPM
	 */
	private void resetRouting() {
		this.getStudentTaskV21().getTaskData().getTask_Data().setRouteFrom("");
		this.getStudentTaskV21().getTaskData().getTask_Data().setRouteTo("");
		this.getStudentTaskV21().getTaskData().getTask_Data().setRoutingReasonStandard("");
	}

	/**
	 * This method invokes the service that updates the users Employee Activity stats 
	 * DST1 = UG, DST2 = PG & DST3 = NMSB
	 */
	public void auditEmployeeActivity(String taskType, String workQ) {
		log("auditEmployeeActivity workQ " + workQ);
		log("auditEmployeeActivity taskType " + taskType);
		String workType = "";
		if (taskType != null && taskType.equalsIgnoreCase("STUDENTAPPLICATIONNMSB")) {
			// This is an NMSB Application non-QA related task
			workType = "NMSB_APPS";
		}

		if (taskType != null && taskType.equalsIgnoreCase("STUDENTAPPLICATION")) {
			if (workQ.equalsIgnoreCase("AHP")) {
				workType = "AHP_APPS";
			} else if (workQ.equalsIgnoreCase("PG") || workQ.equalsIgnoreCase("DST2")) {
				workType = "PG_APPS";
			} else if (workQ.equalsIgnoreCase("NMSB") || workQ.equalsIgnoreCase("DST3")) {
				workType = "NMSB_APPS"; // work queue changed manually to NMSB
			} else {
				workType = "APPLICATIONS";
			}
		}

		if (taskType != null && taskType.equalsIgnoreCase("STUDENTCORRESPONDENCE")) {
			if (workQ.equalsIgnoreCase("AHP")) {
				workType = "AHP_CORR";
			} else if (workQ.equalsIgnoreCase("PG") || workQ.equalsIgnoreCase("DST2")) {
				workType = "PG_CORR";
			} else if (workQ.equalsIgnoreCase("NMSB") || workQ.equalsIgnoreCase("DST3")) {
				workType = "NMSB_CORR";
			} else {
				workType = "GENERAL_CORRES";
			}
		}

		if (taskType != null && taskType.equalsIgnoreCase("STUDENTENQUIRY")) {
			if (workQ.equalsIgnoreCase("AHP")) {
				workType = "AHP_ENQUIRY";
			} else if (workQ.equalsIgnoreCase("PG") || workQ.equalsIgnoreCase("DST2")) {
				workType = "PG_ENQUIRY";
			} else if (workQ.equalsIgnoreCase("NMSB") || workQ.equalsIgnoreCase("DST3")) {
				workType = "NMSB_ENQUIRY";
			} else {
				workType = "STUD_ENQUIRY";
			}
		}

		if (taskType != null && (taskType.equalsIgnoreCase("CHANGEOFCIRCUMSTANCE")
				|| taskType.equalsIgnoreCase("COURSECHANGEWITHDRAWAL"))) {
			// This is a COC or Withdrawal non-QA related task - Attendance Data
			workType = "COC_WITHDRAWAL";
		} else if (taskType != null && taskType.equalsIgnoreCase("STUDENTLOANAPPLICATION")) {
			// This is a loan application task
			workType = "LOANAPPLICATIONS";

		}
		
		log("auditEmployeeActivity workType " + workType);
		String username = this.getFacesContext().getExternalContext().getUserPrincipal().getName();
		if (username != null && username.length() > 0 && workType != null && workType.length() > 0) {
			this.getAuditEmployeeActivity().getParameters().getAuditEmployeeActivity().setUsername(username);
			this.getAuditEmployeeActivity().getParameters().getAuditEmployeeActivity().setWorkType(workType);
			this.getAuditEmployeeActivity().refresh();
		}
	}
	
	/**
	 * Validator method for Pend Due Date control
	 * @param context
	 * @param component
	 * @param value
	 */
	//@SuppressWarnings("deprecation")
	public void pendDateDueInput_validator(javax.faces.context.FacesContext context, javax.faces.component.UIComponent component, java.lang.Object value) {
		java.util.Date dateInput = (Date)value;
		java.util.Date today = new Date();
		//The date should be at least one day in the future
		//if(dateInput.before(today)||(dateInput.getYear()==today.getYear()&&dateInput.getMonth()==today.getMonth()&&dateInput.getDate()==today.getDate())) {
		if (dateInput.before(today) || dateInput.equals(today)) {
			//Redisplay the pend modal dialog on page load
			String errorDialogScript = "Event.waitUntilLoaded(function(){showModalDialogPendDisplay();});";
			this.getControl().setErrorDialogScript(errorDialogScript);
			throw new ValidatorException(new FacesMessage("The pend date must be a date in the future."));	  
		}
	}


	/**
	 * Getter method for the control with id='taskViewForm:disjointForm:reqCompleteHidden'
	 */
	public com.webmethods.caf.faces.component.standard.HtmlInputHidden getReqCompleteHidden()  {
		return (com.webmethods.caf.faces.component.standard.HtmlInputHidden)findComponentInRoot("taskViewForm:disjointForm:reqCompleteHidden");
	}
	
	/**
	 * This method creates a TaskWorkFlowHistory object for the appropriate action performed
	 * @param workFlowActionType
	 * @return taskWorkFlowHistoryItem
	 */
	private STEPS_UI_Student_Task_Docs_TaskWorkFlowHistory createTaskWorkFlowHistoryItem(String workFlowActionType) {
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		//Set up a new STEPS_UI_Tasks_Docs_TaskWorkFlowHistory document, populate it and add it to the list
		STEPS_UI_Student_Task_Docs_TaskWorkFlowHistory taskWorkFlowHistoryItem = new STEPS_UI_Student_Task_Docs_TaskWorkFlowHistory();
		String userID = this.getFacesContext().getExternalContext().getUserPrincipal().getName();
		String taskID = this.getStudentTaskV21().getTaskID();
		String taskType = this.getStudentTaskV21().getTaskData().getTask_Data().getTaskTypeDisplayLabel();
		String date = sdf.format(new java.util.Date());
		taskWorkFlowHistoryItem.setAction(workFlowActionType);		
		taskWorkFlowHistoryItem.setDate(date);
		taskWorkFlowHistoryItem.setTask_id(taskID);
		taskWorkFlowHistoryItem.setTask_type(taskType);
		taskWorkFlowHistoryItem.setUser(userID);
		return taskWorkFlowHistoryItem;
	}
	
	/**
	 * When changing the Correspondence Type to STUDENTCORRESPONDENCE or STUDENTCORRESPONDENCEQA
	 * we have to reassign the task to the chosen work queue.  We also need to update the task data to reflect
	 * this so that subsequent reassignments are also re to the same work queue
	 */
	private void updateTaskTypeWorkQueue() {
		String routeTo = this.getRouteToRequest().getChangeTaskTypeRouteTo();
		if(routeTo!=null && !routeTo.equals("")) {
			if(this.getTaskAttributes().getStudentTaskHelper().isCaseworkWorkQueue(routeTo)) {
				this.getStudentTaskV21().getTaskData().getTask_Data().setWorkQueue(routeTo);	    		
			}
		}
	}


}