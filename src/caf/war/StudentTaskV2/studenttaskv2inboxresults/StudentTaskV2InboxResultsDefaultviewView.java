/**
 * 
 */
package caf.war.StudentTaskV2.studenttaskv2inboxresults;

/**
 * @author BSU-User
 *
 */

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import javax.faces.component.UIComponent;
import javax.faces.component.html.HtmlPanelGroup;
import javax.faces.model.SelectItem;

import com.softwareag.caf.controls.mwsx.PeoplePickerDialog;
import com.webmethods.caf.faces.component.util.ComponentUtils;
import com.webmethods.caf.faces.context.ContextUtils;
import com.webmethods.caf.faces.data.dir.PrincipalModel;
import com.webmethods.caf.faces.data.task.ITask;
import com.webmethods.caf.faces.data.task.ITaskInfo;
import com.webmethods.caf.faces.data.task.TaskDisplayProvider;
import com.webmethods.caf.faces.data.task.TaskProviderUtils;
import com.webmethods.caf.faces.data.task.impl.TaskContentProviderExtended;
import com.webmethods.portal.service.task.TaskSearchQueryTerm;
import com.webmethods.caf.portlet.IPortletURL;
import com.webmethods.portal.PortalException;
import com.webmethods.portal.bizPolicy.IContext;
import com.webmethods.portal.bizPolicy.impl.ContextFactory;
import com.webmethods.portal.framework.impl.PortalServlet;
import com.webmethods.sc.directory.DirectorySystemFactory;
import com.webmethods.sc.directory.IDirectoryPrincipal;
import com.webmethods.sc.directory.IDirectoryRole;
import com.webmethods.sc.directory.IDirectorySession;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "StudentTaskV2InboxResultsDefaultviewView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "StudentTaskV2InboxResults/default", beanType = BeanType.PAGE)
public class StudentTaskV2InboxResultsDefaultviewView extends com.webmethods.caf.faces.bean.task.BaseTaskInboxResultPageBean {

	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;

	private TaskDisplayProvider taskDisplayProvider = null;

	protected TaskSearchQueryTerm m_typeID = new TaskSearchQueryTerm();
	protected TaskContentProviderExtended m_taskContentProvider;
	protected PrincipalModel m_delegatePrincipal = null;
	
	private com.webmethods.caf.faces.data.object.TableSelectItemGroupProvider taskTypeNameMapProvider = null;
	private static final String[][] TASKTYPENAMEMAPPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{TaskTypeNameMapProvider.labelFieldName}", "label"},
		{"#{TaskTypeNameMapProvider.array}", "#{TaskDisplayProvider.taskTypeItems}"},
		{"#{TaskTypeNameMapProvider.valueFieldName}", "value"},
	};
	
	private static final String[][] TASKDISPLAYPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{TaskDisplayProvider.taskInfo}", "#{row.taskInfo}"},
	};

	public TaskDisplayProvider getTaskDisplayProvider()  {
		if (taskDisplayProvider == null) {
		    taskDisplayProvider = (TaskDisplayProvider)resolveExpression("#{TaskDisplayProvider}");
		}
	
	    resolveDataBinding(TASKDISPLAYPROVIDER_PROPERTY_BINDINGS, taskDisplayProvider, "this", true, false);
		return taskDisplayProvider;
	}
	
	private com.webmethods.caf.faces.data.object.ListTableContentProvider selectedTaskInfosProvider = null;
	private static final String[][] SELECTEDTASKINFOSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{SelectedTaskInfosProvider.list}", "#{StudentTaskV2InboxResultsDefaultviewView.selectedTaskInfos}"},
		{"#{SelectedTaskInfosProvider.rowVariable}", "varselectedTaskInfo"},
	};

	private com.webmethods.caf.faces.data.task.impl.TaskContentProviderExtended taskContentProviderExtended = null;
	private static final String[][] TASKCONTENTPROVIDEREXTENDED_PROPERTY_BINDINGS = new String[][] {
		{"#{TaskContentProviderExtended.taskID}", "#{row.taskID}"},
	};

	private static final String[][] TASKCONTENTPROVIDEREXTENDEDFORLIST_PROPERTY_BINDINGS = new String[][] {
		{"#{TaskContentProviderExtended.taskID}", "#{selectedTaskRow.taskID}"},
	};

	private TaskDisplayProvider taskDisplayProviderForDialog = null;
	private static final String[][] TASKDISPLAYPROVIDERFORDIALOG_PROPERTY_BINDINGS = new String[][] {
		{"#{TaskDisplayProviderForDialog.taskID}", "#{selectedTaskRow.taskID}"},
	};
	
	public com.webmethods.caf.faces.data.object.TableSelectItemGroupProvider getTaskTypeNameMapProvider()  {
		if (taskTypeNameMapProvider == null) {
		    taskTypeNameMapProvider = (com.webmethods.caf.faces.data.object.TableSelectItemGroupProvider)resolveExpression("#{TaskTypeNameMapProvider}");
		}
	
	    resolveDataBinding(TASKTYPENAMEMAPPROVIDER_PROPERTY_BINDINGS, taskTypeNameMapProvider, null, false, true);
		return taskTypeNameMapProvider;
	}
	
	
	/*
	 * TaskContentProvider with binding to a list control exposing 'row' 
	 */
	public com.webmethods.caf.faces.data.task.impl.TaskContentProviderExtended getTaskContentProviderExtended()  {
		if (taskContentProviderExtended == null) {
		    taskContentProviderExtended = (com.webmethods.caf.faces.data.task.impl.TaskContentProviderExtended)resolveExpression("#{TaskContentProviderExtended}");
		}
	
	    resolveDataBinding(TASKCONTENTPROVIDEREXTENDED_PROPERTY_BINDINGS, taskContentProviderExtended, "taskContentProviderExtended", false, false);
		return taskContentProviderExtended;
	}


	/*
	 * TaskContentProvider with binding to a list control exposing 'selectedTaskRow' 
	 */
	public com.webmethods.caf.faces.data.task.impl.TaskContentProviderExtended getTaskContentProviderExtendedForList()  {
		if (taskContentProviderExtended == null) {
		    taskContentProviderExtended = (com.webmethods.caf.faces.data.task.impl.TaskContentProviderExtended)resolveExpression("#{TaskContentProviderExtended}");
		}
	
		resolveDataBinding(TASKCONTENTPROVIDEREXTENDEDFORLIST_PROPERTY_BINDINGS, taskContentProviderExtended, "taskContentProviderExtended", true, false);
		return taskContentProviderExtended;
	}

	/**
	 * Getter method for the control with id='searchResultsTableControl'
	 */
	public com.webmethods.caf.faces.component.table.html.DataTable getSearchResultsTableControl() {
		return (com.webmethods.caf.faces.component.table.html.DataTable) findComponentInRoot("searchResultsTableControl");
	}

	/**
	 * Getter method for the control with id=':searchResultsForm:delegatePrincipalPicker'
	 */
	public PeoplePickerDialog getDelegatePrincipalPicker()  {
		return (PeoplePickerDialog)findComponentInRoot(":searchResultsForm:delegatePrincipalPicker");
	}


	/**
	 * Getter method for the control with id=':searchResultsForm:panelDelegateConfirm'
	 */
	public javax.faces.component.html.HtmlPanelGroup getPanelDelegateConfirm()  {
		return (javax.faces.component.html.HtmlPanelGroup)findComponentInRoot(":searchResultsForm:panelDelegateConfirm");
	}
	
	public void doDelegateCancel() {
	}
	
	protected String getDelegatePrincipalID() {
		String principalUID = null;
		if( m_delegatePrincipal != null ) {
			return m_delegatePrincipal.getPrincipalID();
		}
		return principalUID;
	}

	public void doDelegateSelectedTasks() {
		String currentUserID = TaskProviderUtils.getCurrentUserID();
		String delegateToID = getDelegatePrincipalID(); 

		List<String> selectedTaskIDs = getSelectedTaskIDs();
		TaskProviderUtils.delegateTasks(selectedTaskIDs, currentUserID, delegateToID);
		getTaskSearchProvider().refresh();
	
	}
	
	/*
	 * Build a list of selected taskIDs
     */
    @SuppressWarnings("unchecked")
    public List<String> getSelectedTaskIDs() {
        @SuppressWarnings("rawtypes")
        Collection coll = getTaskSearchProvider().getRowSelectedIds();
        return new ArrayList<String>(coll);
    }
	
    /*
	 * Get the task content provider
     */
    protected TaskContentProviderExtended getTaskContentProvider( String taskID ) {
    	if( m_taskContentProvider == null ) {
    		m_taskContentProvider = new TaskContentProviderExtended();
        	m_taskContentProvider.setAutoAccept(false);
        	m_taskContentProvider.setNeedAcceptToUpdate(false);
    	}
    	m_taskContentProvider.setTaskID( taskID );
    	return m_taskContentProvider;
    }

	public String getPortletResource( String key ) {
	    return (String)getActivePreferencesBean().getPortletResourcesProvider().getValue( key );
	}

	/*
	 * Build a list of selected ITasksInfo
     */
	@SuppressWarnings("unchecked")
	public List<ITaskInfo> getSelectedTaskInfos() {

		List<ITaskInfo> selectedTasks = new ArrayList<ITaskInfo>(0x10);
		Collection<String> coll = getTaskSearchProvider().getRowSelectedIds();
		if (coll != null) {
			try {
				for( String rowID : coll ) {
					TaskContentProviderExtended tp = getTaskContentProvider(rowID);
					selectedTasks.add(tp.getTaskInfo());
				}
			} catch (Exception ex) {
				String s = getPortletResource( "getselectedids.error");
				ContextUtils.error( s, ex );
			}
		}
		return selectedTasks;
	}


	public com.webmethods.caf.faces.data.object.ListTableContentProvider getSelectedTaskInfosProvider()  {
		if (selectedTaskInfosProvider == null) {
		    selectedTaskInfosProvider = (com.webmethods.caf.faces.data.object.ListTableContentProvider)resolveExpression("#{SelectedTaskInfosProvider}");
		}
	
	    resolveDataBinding(SELECTEDTASKINFOSPROVIDER_PROPERTY_BINDINGS, selectedTaskInfosProvider, "selectedTaskInfosProvider", false, false);
		return selectedTaskInfosProvider;
	}

	/**
	 * Action Event Handler for the control with id='commandDelegate'
	 */
	public String commandDelegate_action() {
	    doDelegateSelectedTasks();
	    return null;
	}
	
	public PrincipalModel getDelegatePrincipal() {
		return m_delegatePrincipal;
	}
	
	public void setDelegatePrincipal( PrincipalModel newVal ) {
		m_delegatePrincipal = newVal;
	}
	
	public List<SelectItem> getDelegatePrincipalDisplayList() {
		// can currently only select one principal
		List<SelectItem> displayNameList = new ArrayList<SelectItem>();
		PrincipalModel principalModel = getDelegatePrincipal();
		if( principalModel != null ) {
			String principalUID = principalModel.getPrincipalID();
			displayNameList.add( new SelectItem(principalUID, principalUID) );
		}
		return displayNameList;
	}
	
	public void setDelegatePrincipalDisplayList( List<SelectItem> newVal ) {
		// do nothing
	}
	
	public TaskDisplayProvider getTaskDisplayProviderForDialog()  {
		if (taskDisplayProviderForDialog == null) {
		    taskDisplayProviderForDialog = (TaskDisplayProvider)resolveExpression("#{TaskDisplayProviderForDialog}");
		}
	
	    resolveDataBinding(TASKDISPLAYPROVIDERFORDIALOG_PROPERTY_BINDINGS, taskDisplayProviderForDialog, "taskDisplayProviderForDialog", true, false);
		return taskDisplayProviderForDialog;
	}
	
	/*
	 * Copy the confirmation list of selected tasks to the bottom of
	 * the principal picker dialog, as well as add action listeners to the 'applyButton' of the picker
	 * (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.search.BaseSearchResultPageBean#beforeRenderResponse()
	 */
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		try {
			PeoplePickerDialog dialog = getDelegatePrincipalPicker(); 
			if( !dialog.getAttributes().containsKey("principalPickerCopied") ) {
				dialog.ensureEmbeddedViewIsLoaded();
				HtmlPanelGroup panel = getPanelDelegateConfirm();
				UIComponent copyPanel = ComponentUtils.copyComponent( getFacesContext(), panel);
				copyPanel.setRendered(true);
				dialog.getChildren().add( copyPanel );
				dialog.getAttributes().put( "principalPickerCopied", true );
			}
		}
		catch (Exception ex) {
			String s = getPortletResource( "task.delegation.prerender.error" );
			ContextUtils.error( s, ex );
		}
		
		this.processHideColumnsVariables();
		this.refreshTaskProviders();
		// The filtering of client-side search no longer works in V2.
		// This should be carried out by restricting the Task Type drop-down in the InboxBar
		//this.filterTaskList();
		
		// reset the display providers so they reload fresh task info 
		// if we ask for task info that the provider is already aligned on
		//getTaskDisplayProvider().reset();
		//getTaskDisplayProviderForDialog().reset();
	}
	
	@Override
	protected void afterRenderResponse() {
		super.afterRenderResponse();
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle("");
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle("");
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage("");
		this.setIsErrorPresent(false);
	}
	
	/**
	 * Filter the task list for Team Leader and Quality Assurance tasks depending on users roles
	 */
	@SuppressWarnings("unchecked")
	private void filterTaskList() {
		boolean isUserTL = false;
		boolean isUserQA = false;
		IDirectorySession ids = DirectorySystemFactory.getDirectorySystem().createSession();
		IDirectoryPrincipal user = ids.lookupPrincipalByName(this.getFacesContext().getExternalContext().getUserPrincipal().getName(), IDirectoryPrincipal.TYPE_USER);
		ArrayList<IDirectoryRole> roles = (ArrayList<IDirectoryRole>)ids.getRoleMembership(user.getID());
		for(IDirectoryRole role : roles) {
			if(role.getName().equalsIgnoreCase("STEPSTLRole")) {
				isUserTL = true;
			} else if(role.getName().equalsIgnoreCase("STEPSQARole")) {
				isUserQA = true;
			}
		}
		List<com.webmethods.caf.faces.data.task.ITask> originalTaskList = (List<ITask>) this.getTaskSearchProvider().getList();
		List<com.webmethods.caf.faces.data.task.ITask> newTaskList = new ArrayList<com.webmethods.caf.faces.data.task.ITask>();
		
		// Check if list is null
		if (originalTaskList != null && !originalTaskList.isEmpty()) {
			for (com.webmethods.caf.faces.data.task.ITask task : originalTaskList) {
				boolean containsTLRole = false;
				boolean containsQARole = false;

				try {
					String[] assignedTo = task.getTaskInfo().getAssignedToList();
					for (String s : assignedTo) {
						if (s.endsWith("tlq") || s.endsWith("TLQ")) {
							containsTLRole = true;
						}
						if (s.endsWith("qaq") || s.endsWith("QAQ")) {
							containsQARole = true;
						}
						if ((containsTLRole && !isUserTL) || (containsQARole && !isUserQA)) {
							// do nothing, task isn't viewable by this user
						} else {
							newTaskList.add(task);
						}

					}
				} catch (Exception e) {
					log(e);
				}
			}
		}
		this.getTaskSearchProvider().setList(newTaskList);
	}



	/**
	 * Action Event Handler for the control with id='commandUndelegate'
	 */
	public String commandUndelegate_action() {
		String currentUserID = TaskProviderUtils.getCurrentUserID();
		List<String> selectedTaskIDs = getSelectedTaskIDs();
		TaskProviderUtils.undelegateTasks(selectedTaskIDs, currentUserID);
		getTaskSearchProvider().refresh();

	    return null;
	}


	/**
	 * Action Event Handler for the control with id='buttonManageDelegate'
	 */
	public String buttonManageDelegate_action() {
	    return null;
	}

	/**
	 * Opens task details
	 */
	public void openTask(boolean accepted) throws Exception {
		String taskPageAlias = this.getStudentTaskV2InboxResults().getTaskDetailsPage();
		String taskPortletAlias = this.getStudentTaskV2InboxResults().getTaskDetailsPortlet();
		String currentTaskID = PortalServlet.getCurrentRequest().getParameter("currentTaskID");
		String currentStudRef = PortalServlet.getCurrentRequest().getParameter("currentStudRef");


		IPortletURL portletURL = createRenderUrl();
		portletURL.clearParameters();
		portletURL.clearState();

		// Set the task page, portlet, finish URL and task ID preference
		portletURL.setBaseURL(taskPageAlias);
		portletURL.setPortlet(taskPortletAlias);
		portletURL.setParameter("taskID", currentTaskID);

		IPortletURL finishURL = createActionUrl();
		finishURL.setGlobalParameter(IPortletURL.GLOBAL_PARAMETER_KEEP_STATE, "true");
		//finishURL.setTargetAction("#{StudentIndexedTaskInboxResultsDefaultviewView.taskSearchProvider.refresh}"); invalid action
		portletURL.setParameter("finishUrl", finishURL.toString());
		portletURL.setParameter("renderPortlet","true");

		// Set the taskAction parameter to "ACCEPTED" or "VIEWED" as appropriate
		if (accepted) {
			portletURL.setParameter("taskAction", "ACCEPTED");
			// If the task is accepted, lock the task for the user before navigating to students record
			this.getRequestLock().getParameters().getRequestLock().setEmployee_in(this.getFacesContext().getExternalContext().getUserPrincipal().getName());
			this.getRequestLock().getParameters().getRequestLock().setReference_id_type("STUDENT");
			this.getRequestLock().getParameters().getRequestLock().setReference_id_in(currentStudRef);
			this.getRequestLock().refresh();
		} else {
			portletURL.setParameter("taskAction", "VIEWED");
		}

		// Set the record locking portlet preferences
		IPortletURL recordLockPortlet = portletURL.addPortletURL("steps.pages.application.studentrecord.navigation.recordlock");
		recordLockPortlet.setParameter("executeLock", "true");
		recordLockPortlet.setParameter("showUpdateButton", "false");
		recordLockPortlet.setParameter("referenceIDType", "STUDENT");
		recordLockPortlet.setParameter("editMode", "true");
		recordLockPortlet.setParameter("Refresh", "true");
		if (currentStudRef != null) {
			recordLockPortlet.setParameter("referenceID", currentStudRef);
		}

		// Set the employee activity portlet preference
		IPortletURL employeeActivityPortlet = portletURL.addPortletURL("steps.pages.application.studentrecord.navigation.employeeactivity");
		employeeActivityPortlet.setParameter("renderPortlet", "false");
		employeeActivityPortlet.setParameter("stud_ref_no", currentStudRef);

		// Set the session navigation portlet preference
		IPortletURL sessionNavigationPortlet = portletURL.addPortletURL("steps.pages.application.studentrecord.navigation.sessionnavigation");
		sessionNavigationPortlet.setParameter("stud_ref_no", currentStudRef);

		this.updateRequestSessionAttributes();

		this.getFacesContext().getExternalContext().redirect(portletURL.toString());	
	}	
	
	private void updateRequestSessionAttributes() {
		// Ranj Benning - 26/05/2014 - CR197 - Defect 001 - Shades of Red not clearing 
		// Set session attribute 'resetEDM' to true to indicate that EDM portlet should be reset before it is rendered. 
		PortalServlet.getCurrentRequest().getSession().setAttribute("resetEDM", "true");
		
		IContext context;// Defect 333
		try {
			context = ContextFactory.acquireContext(false);
			context.setAttribute("sourcesn", "INBOXRESULTS", IContext.SCOPE_SESSION);// Set source of request for Session navigation bar
			context.setAttribute("sourcepn", "INBOXRESULTS", IContext.SCOPE_SESSION);// Set source of request for Portlet navigation bar
		} catch (PortalException e) {
			log(e);
		}
	}

	
	/**
	 * Accepts and opens task
	 */
	public void acceptAndOpenTask() throws Exception {
		log("****************acceptAndOpenTask");
		TaskContentProviderExtended task1 = new TaskContentProviderExtended();
		
		PortalServlet.getCurrentRequest().getSession().setAttribute("jaishree","true");
		String currentTaskID = PortalServlet.getCurrentRequest().getParameter( "currentTaskID");

		task1.setTaskID(currentTaskID);
		
		// We need to establish if the task was accepted in this method.
		// After task1.acceptTask() is called we use this boolean to find this out
		boolean accepted = task1.getTaskInfo().getAcceptedByList().length != 0;		
		boolean acceptedBefore = task1.getTaskInfo().isCurrentUserAccepted();		
		boolean acceptedByOther = (accepted && (!task1.getTaskInfo().getAcceptedByList()[0].equalsIgnoreCase(this.getFacesContext().getExternalContext().getUserPrincipal().getName())));
		
		this.setAutoAccept(false);
		try {
			if (accepted) {
				if (!acceptedByOther) {
					if (!acceptedBefore) {
						this.setAutoAccept(true);
						task1.acceptTask();
					} else {
						this.setAutoAccept(false);
					}
				} else {
					this.setAutoAccept(false);
				}
			} else {
				this.setAutoAccept(true);
				task1.acceptTask();
			}
			if (!task1.getTaskInfo().isCurrentUserAccepted() && this.autoAccept) {
				task1.acceptTask();
			}
		} catch (Exception e) {
			log(e);
		}

		// If the task has been accepted in this method call notify the
		// openTask() method appropriately
		if (task1.getTaskInfo().isCurrentUserAccepted()) {
			openTask(true);
		} else {
			this.createMessage("Student Task Inbox", "warning", "You may not accept this task because it is already accepted by another user");
			this.setIsErrorPresent(true);
		}

	}	
	
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};

	private transient caf.war.StudentTaskV2.studenttaskv2inboxresults.StudentTaskV2InboxResults studentTaskV2InboxResults = null;

	private caf.war.StudentTaskV2.studenttaskv2inboxresults.StudentTaskV2SearchProvider taskSearchProvider = null;

	private java.lang.Boolean isErrorPresent;

	private transient caf.war.StudentTaskV2.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;

	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] {
		{"#{CreateErrorTag.authCredentials.authenticationMethod}", "1"},
		{"#{CreateErrorTag.authCredentials.requiresAuth}", "true"},
	};

	private static final String[][] TASKSEARCHPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{taskSearchProvider.searchQuery.taskTypeID.value}", "2FAD9E78-AD6F-50D2-FA3B-628375B5C488"},
		{"#{taskSearchProvider.rowIdBinding}", "#{row.taskInfo.taskID}"},
		{"#{taskSearchProvider.searchQuery.taskID.value}", "#{StudentTaskV2InboxResultsDefaultviewView.activeSearchQuery.refineFields.taskID}"},
		{"#{taskSearchProvider.searchQuery.priority.value}", "#{StudentTaskV2InboxResultsDefaultviewView.activeSearchQuery.refineFields.priority}"},
		{"#{taskSearchProvider.searchQuery.createdDateRange}", "#{StudentTaskV2InboxResultsDefaultviewView.activeSearchQuery.refineFields.createdDateRange}"},
		{"#{taskSearchProvider.searchQuery.modifiedDateRange}", "#{StudentTaskV2InboxResultsDefaultviewView.activeSearchQuery.refineFields.modifiedDateRange}"},
		{"#{taskSearchProvider.searchQuery.expirationDateRange}", "#{StudentTaskV2InboxResultsDefaultviewView.activeSearchQuery.refineFields.expirationDateRange}"},
		{"#{taskSearchProvider.searchQuery.acceptedByCurrent.value}", "#{StudentTaskV2InboxResultsDefaultviewView.activeSearchQuery.refineFields.acceptedByCurrentUser}"},
		{"#{taskSearchProvider.searchQuery.invocationID}", "#{StudentTaskV2InboxResultsDefaultviewView.activeSearchQuery.invocationID}"},
		{"#{taskSearchProvider.searchQuery.maxResults}", "#{StudentTaskV2InboxResultsDefaultviewView.activeSearchQuery.maxResults}"},
		{"#{taskSearchProvider.autoRefresh}", "#{not emptyStudentTaskV2InboxResultsDefaultviewView.activeSearchQueryString}"},
		{"#{taskSearchProvider.pagingSize}", "20"},
		{"#{taskSearchProvider.searchQuery.showNonActiveTasks}", "false"},		
		{"#{taskSearchProvider.searchQuery.studRefNum.operator}", "="},
		{"#{taskSearchProvider.searchQuery.studRefNum.value}", "#{activePageBean.activeSearchQuery.refineFields[\"studRefNum\"]}"},
		{"#{taskSearchProvider.searchQuery.studRefNum.fields}", "studRefNum"},
		{"#{taskSearchProvider.searchQuery.forenames.operator}", "like"},
		{"#{taskSearchProvider.searchQuery.forenames.value}", "#{activePageBean.activeSearchQuery.refineFields[\"forenames\"]}"},
		{"#{taskSearchProvider.searchQuery.forenames.fields}", "forenames"},
		{"#{taskSearchProvider.searchQuery.surname.operator}", "like"},
		{"#{taskSearchProvider.searchQuery.surname.value}", "#{activePageBean.activeSearchQuery.refineFields[\"surname\"]}"},
		{"#{taskSearchProvider.searchQuery.surname.fields}", "surname"},
		{"#{taskSearchProvider.searchQuery.instCode.operator}", "="},
		{"#{taskSearchProvider.searchQuery.instCode.value}", "#{activePageBean.activeSearchQuery.refineFields[\"instCode\"]}"},
		{"#{taskSearchProvider.searchQuery.instCode.fields}", "instCode"},
		{"#{taskSearchProvider.searchQuery.instName.operator}", "like"},
		{"#{taskSearchProvider.searchQuery.instName.value}", "#{activePageBean.activeSearchQuery.refineFields[\"instName\"]}"},
		{"#{taskSearchProvider.searchQuery.instName.fields}", "instName"},
		{"#{taskSearchProvider.searchQuery.crseCode.operator}", "="},
		{"#{taskSearchProvider.searchQuery.crseCode.value}", "#{activePageBean.activeSearchQuery.refineFields[\"crseCode\"]}"},
		{"#{taskSearchProvider.searchQuery.crseCode.fields}", "crseCode"},
		{"#{taskSearchProvider.searchQuery.crseName.operator}", "like"},
		{"#{taskSearchProvider.searchQuery.crseName.value}", "#{activePageBean.activeSearchQuery.refineFields[\"crseName\"]}"},
		{"#{taskSearchProvider.searchQuery.crseName.fields}", "crseName"},
		{"#{taskSearchProvider.searchQuery.nino.operator}", "="},
		{"#{taskSearchProvider.searchQuery.nino.value}", "#{activePageBean.activeSearchQuery.refineFields[\"nino\"]}"},
		{"#{taskSearchProvider.searchQuery.nino.fields}", "nino"},
		{"#{taskSearchProvider.searchQuery.slc_ref_no.operator}", "="},
		{"#{taskSearchProvider.searchQuery.slc_ref_no.value}", "#{activePageBean.activeSearchQuery.refineFields[\"slc_ref_no\"]}"},
		{"#{taskSearchProvider.searchQuery.slc_ref_no.fields}", "slc_ref_no"},
		{"#{taskSearchProvider.searchQuery.dob.operator}", "="},
		{"#{taskSearchProvider.searchQuery.dob.value}", "#{activePageBean.activeSearchQuery.refineFields[\"dob\"]}"},
		{"#{taskSearchProvider.searchQuery.dob.fields}", "dob"},
		{"#{taskSearchProvider.searchQuery.sortableDob.operator}", "="},
		{"#{taskSearchProvider.searchQuery.sortableDob.value}", "#{activePageBean.activeSearchQuery.refineFields[\"sortableDob\"]}"},
		{"#{taskSearchProvider.searchQuery.sortableDob.fields}", "sortableDob"},
		{"#{taskSearchProvider.searchQuery.postCode.operator}", "="},
		{"#{taskSearchProvider.searchQuery.postCode.value}", "#{activePageBean.activeSearchQuery.refineFields[\"postCode\"]}"},
		{"#{taskSearchProvider.searchQuery.postCode.fields}", "postCode"},
		{"#{taskSearchProvider.searchQuery.dateDue.operator}", "="},
		{"#{taskSearchProvider.searchQuery.dateDue.value}", "#{activePageBean.activeSearchQuery.refineFields[\"dateDue\"]}"},
		{"#{taskSearchProvider.searchQuery.dateDue.fields}", "dateDue"},
		{"#{taskSearchProvider.searchQuery.sortableDateDue.operator}", "="},
		{"#{taskSearchProvider.searchQuery.sortableDateDue.value}", "#{activePageBean.activeSearchQuery.refineFields[\"sortableDateDue\"]}"},
		{"#{taskSearchProvider.searchQuery.sortableDateDue.fields}", "sortableDateDue"},
		{"#{taskSearchProvider.searchQuery.dateReceived.operator}", "="},
		{"#{taskSearchProvider.searchQuery.dateReceived.value}", "#{activePageBean.activeSearchQuery.refineFields[\"dateReceived\"]}"},
		{"#{taskSearchProvider.searchQuery.dateReceived.fields}", "dateReceived"},
		{"#{taskSearchProvider.searchQuery.sortableDateReceived.operator}", "="},
		{"#{taskSearchProvider.searchQuery.sortableDateReceived.value}", "#{activePageBean.activeSearchQuery.refineFields[\"sortableDateReceived\"]}"},
		{"#{taskSearchProvider.searchQuery.sortableDateReceived.fields}", "sortableDateReceived"},
		{"#{taskSearchProvider.searchQuery.taskType.operator}", "="},
		{"#{taskSearchProvider.searchQuery.taskType.value}", "#{activePageBean.activeSearchQuery.refineFields[\"taskType\"]}"},
		{"#{taskSearchProvider.searchQuery.taskType.fields}", "taskType"},
		{"#{taskSearchProvider.searchQuery.taskstatus.operator}", "="},
		{"#{taskSearchProvider.searchQuery.taskstatus.value}", "#{activePageBean.activeSearchQuery.refineFields[\"taskstatus\"]}"},
		{"#{taskSearchProvider.searchQuery.taskstatus.fields}", "taskstatus"},
		{"#{taskSearchProvider.searchQuery.workQueue.operator}", "="},
		{"#{taskSearchProvider.searchQuery.workQueue.value}", "#{activePageBean.activeSearchQuery.refineFields[\"workQueue\"]}"},
		{"#{taskSearchProvider.searchQuery.workQueue.fields}", "workQueue"},
		{"#{taskSearchProvider.searchQuery.taskTypeDisplayLabel.operator}", "="},
		{"#{taskSearchProvider.searchQuery.taskTypeDisplayLabel.value}", "#{activePageBean.activeSearchQuery.refineFields[\"taskTypeDisplayLabel\"]}"},
		{"#{taskSearchProvider.searchQuery.taskTypeDisplayLabel.fields}", "taskTypeDisplayLabel"},
		{"#{taskSearchProvider.searchQuery.category.operator}", "="},
		{"#{taskSearchProvider.searchQuery.category.value}", "#{activePageBean.activeSearchQuery.refineFields[\"category\"]}"},
		{"#{taskSearchProvider.searchQuery.category.fields}", "category"},
		{"#{taskSearchProvider.searchQuery.categoryDisplayLabel.operator}", "="},
		{"#{taskSearchProvider.searchQuery.categoryDisplayLabel.value}", "#{activePageBean.activeSearchQuery.refineFields[\"categoryDisplayLabel\"]}"},
		{"#{taskSearchProvider.searchQuery.categoryDisplayLabel.fields}", "categoryDisplayLabel"},
	};

	private transient caf.war.StudentTaskV2.wsclient.steps_ui_core.recordlocking.wsd.requestlock_wsd.RequestLock_WSC requestLock = null;

	private static final String[][] REQUESTLOCK_PROPERTY_BINDINGS = new String[][] {
		{"#{requestLock.authCredentials.authenticationMethod}", "1"},
		{"#{requestLock.authCredentials.requiresAuth}", "true"},
		{"#{requestLock.autoRefresh}", "false"},
		{"#{requestLock.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Core.RecordLocking.WSD:requestLock_WSD"},
		{"#{requestLock.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{requestLock.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
	};

	private java.lang.Boolean hideNonSearchableResultsColumns;

	private java.lang.Boolean autoAccept;

	/**
	 * Initialize page
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		    this.setIsErrorPresent(false);
		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;	
	}


	public caf.war.StudentTaskV2.studenttaskv2inboxresults.StudentTaskV2InboxResults getStudentTaskV2InboxResults()  {
		if (studentTaskV2InboxResults == null) {
		    studentTaskV2InboxResults = (caf.war.StudentTaskV2.studenttaskv2inboxresults.StudentTaskV2InboxResults)resolveExpression("#{StudentTaskV2InboxResults}");
		}
		return studentTaskV2InboxResults;
	}


	public caf.war.StudentTaskV2.studenttaskv2inboxresults.StudentTaskV2SearchProvider getTaskSearchProvider()  {
		if (taskSearchProvider == null) {
		    taskSearchProvider = (caf.war.StudentTaskV2.studenttaskv2inboxresults.StudentTaskV2SearchProvider)resolveExpression("#{StudentTaskV2SearchProvider}");
		}
	
	    resolveDataBinding(TASKSEARCHPROVIDER_PROPERTY_BINDINGS, taskSearchProvider, "taskSearchProvider", false, false);
		return taskSearchProvider;
	}


	public java.lang.Boolean getIsErrorPresent()  {
		
		return isErrorPresent;
	}


	public void setIsErrorPresent(java.lang.Boolean isErrorPresent)  {
		this.isErrorPresent = isErrorPresent;
	}


	public caf.war.StudentTaskV2.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag()  {
		if (createErrorTag == null) {
		    createErrorTag = (caf.war.StudentTaskV2.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC)resolveExpression("#{CreateErrorTag}");
		}
	
	    resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}


	public caf.war.StudentTaskV2.wsclient.steps_ui_core.recordlocking.wsd.requestlock_wsd.RequestLock_WSC getRequestLock()  {
		if (requestLock == null) {
		    requestLock = (caf.war.StudentTaskV2.wsclient.steps_ui_core.recordlocking.wsd.requestlock_wsd.RequestLock_WSC)resolveExpression("#{RequestLock}");
		}
	
	    resolveDataBinding(REQUESTLOCK_PROPERTY_BINDINGS, requestLock, "requestLock", false, false);
		return requestLock;
	}


	public void setRequestLock(caf.war.StudentTaskV2.wsclient.steps_ui_core.recordlocking.wsd.requestlock_wsd.RequestLock_WSC requestLock)  {
		this.requestLock = requestLock;
	}


	public java.lang.Boolean getHideNonSearchableResultsColumns()  {
		
		return hideNonSearchableResultsColumns;
	}


	public void setHideNonSearchableResultsColumns(java.lang.Boolean hideNonSearchableResultsColumns)  {
		this.hideNonSearchableResultsColumns = hideNonSearchableResultsColumns;
	}


	public java.lang.Boolean getAutoAccept()  {
		
		return autoAccept;
	}


	public void setAutoAccept(java.lang.Boolean autoAccept)  {
		this.autoAccept = autoAccept;
	}
	
	private void createMessage(String title, String style, String message) {
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setTitle(title);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setStyle(style);
		this.getCreateErrorTag().getParameters().getCreateErrorTag().setMessage(message);
		this.getCreateErrorTag().refresh();
	}
	
	/**
	 * Determine if hideable columns are to be hidden
	 */
	private void processHideColumnsVariables() {
		 /*Direct binding of the HideAcceptedByOthers preference value to
		 * the DoNotShowAcceptedByOthers property of the TaskSearchProvider
		 * leads to an java.lang.IllegalArgumentException being thrown.
		 * Therefore before refreshing the provider we should set
		 * DoNotShowAcceptedByOthers
		 * to a primitive boolean value. 
		 */ 
		Boolean hideAcceptedByOthers = null;
		try {
			hideAcceptedByOthers = this.getStudentTaskV2InboxResults().getHideAcceptedByOthers();
		} catch (Exception ex) {
			log("Exception thrown in StudentTaskInboxResultsDefaultviewView.java");
			log(ex.toString());
		}

		// If the HideAcceptedByOthers preference is specified use it.
		if (hideAcceptedByOthers != null) {
			this.getTaskSearchProvider().getSearchQuery().setDoNotShowAcceptedByOthers(hideAcceptedByOthers.booleanValue());
		} else { // Otherwise assume the value to be true.
			this.getTaskSearchProvider().getSearchQuery().setDoNotShowAcceptedByOthers(true);
		}

		// Similarly for hideNonSearchableResultsColumns preference value
		Boolean hideNonSearchableResultsColumns = null;
		try {
			hideNonSearchableResultsColumns = this.getStudentTaskV2InboxResults().getHideNonSearchableColumns();
		} catch (Exception ex) {
			log("Exception thrown in StudentTaskInboxResultsDefaultviewView.java");
			log(ex.toString());
		}

		// If the hideNonSearchableResultsColumns preference is specified use it.
		if (hideNonSearchableResultsColumns != null) {
			this.setHideNonSearchableResultsColumns(hideNonSearchableResultsColumns.booleanValue());
		} else { // Otherwise assume the value to be true.
			this.setHideNonSearchableResultsColumns(true);
		}
	}
	
	private void refreshTaskProviders() {
		// Line added to refresh inbox results prior to rendering NP 15/04/2009
		this.getTaskSearchProvider().refresh();
		this.getTaskSearchProvider().refreshPage(); // DEFECT 142 - Indexed Task Requires THIS
		// reset the display providers so they reload fresh task info
		// if we ask for task info that the provider is already aligned on
		getTaskDisplayProvider().reset();
		getTaskDisplayProviderForDialog().reset();
	}      


	
}	