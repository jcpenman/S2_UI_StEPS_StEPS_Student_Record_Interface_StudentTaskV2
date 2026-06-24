/**
 * 
 */
package caf.war.StudentTaskV2.studenttaskv2inboxbar;

/**
 * @author BSU-User
 *
 */

import com.webmethods.caf.faces.data.object.DateRange;
import com.webmethods.caf.faces.search.saved.DboSavedSearchProvider;
import com.webmethods.caf.faces.search.saved.ISavedSearchProvider;
import com.webmethods.portal.PortalException;
import com.webmethods.portal.bizPolicy.IContext;
import com.webmethods.portal.bizPolicy.impl.ContextFactory;
import com.webmethods.caf.faces.search.query.ISearchQuery;

import java.util.Map;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;
import javax.servlet.http.HttpServletRequest;

import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "StudentTaskV2InboxBarDefaultviewView")
@RequestScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "StudentTaskV2InboxBar/default", beanType = BeanType.PAGE)
public class StudentTaskV2InboxBarDefaultviewView extends com.webmethods.caf.faces.bean.task.BaseTaskInboxBarPageBean {
 
	/**
	 * Determines if a de-serialized file is compatible with this class.
	 *
	 * Maintainers must change this value if and only if the new version
	 * of this class is not compatible with old versions. See Sun docs
	 * for <a href=http://java.sun.com/j2se/1.5.0/docs/guide/serialization/spec/version.html> 
	 * details. </a>
	 */
	private static final long serialVersionUID = 1L;

	private com.webmethods.caf.faces.data.object.TableSelectItemGroupProvider taskPriorityMapProvider = null;

	private static final String[][] TASKPRIORITYMAPPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{TaskPriorityMapProvider.labelFieldName}", "label"},
		{"#{TaskPriorityMapProvider.array}", "#{TaskDisplayProvider.taskPriorityItems}"},
		{"#{TaskPriorityMapProvider.valueFieldName}", "value"},
	};
	
	public com.webmethods.caf.faces.data.object.TableSelectItemGroupProvider getTaskPriorityMapProvider()  {
		if (taskPriorityMapProvider == null) {
		    taskPriorityMapProvider = (com.webmethods.caf.faces.data.object.TableSelectItemGroupProvider)resolveExpression("#{TaskPriorityMapProvider}");
		}
	
	    resolveDataBinding(TASKPRIORITYMAPPROVIDER_PROPERTY_BINDINGS, taskPriorityMapProvider, null, false, true);
		return taskPriorityMapProvider;
	}

	/* (non-Javadoc)
	 * @see com.webmethods.caf.faces.bean.search.BaseSearchBarPageBean#getSavedSearchProvider()
	 */
	public ISavedSearchProvider getSavedSearchProvider() {
		if (fSavedSearchProvider == null) {
			fSavedSearchProvider = new DboSavedSearchProvider(getSearchQueryFactory(), "Student Task V2 Saved Searches" );
		}
		return fSavedSearchProvider;
	}
	
	public DateRange getCreatedRange() {
		return (DateRange)getActiveSearchQuery().getRefineFields().get( "createdDateRange" );
	}

	public void setCreatedRange( DateRange newVal ) {
		getActiveSearchQuery().getRefineFields().put( "createdDateRange", newVal );
	}

	public DateRange getModifiedRange() {
		return (DateRange)getActiveSearchQuery().getRefineFields().get( "modifiedDateRange" );
	}
	
	public void setModifiedRange( DateRange newVal ) {
		getActiveSearchQuery().getRefineFields().put( "modifiedDateRange", newVal );
	}
	
	public DateRange getExpiredRange() {
		return (DateRange)getActiveSearchQuery().getRefineFields().get( "expirationDateRange" );
	}
	
	public void setExpiredRange( DateRange newVal ) {
		getActiveSearchQuery().getRefineFields().put( "expirationDateRange", newVal );
	}
	
	public Boolean getAcceptedByCurrentUser() {
		Boolean retVal = null;
		Object o = getActiveSearchQuery().getRefineFields().get( "acceptedByCurrentUser" ); //$NON-NLS-1$
		if( o != null && o instanceof Boolean ) {
			retVal = ((Boolean)o);
		}
		return retVal;
	}
	
	public void setAcceptedByCurrentUser( Boolean newVal ) {
		// Only store a true value, false value is stored as null
		// (to prevent only displaying search results where acceptedByCurrent is false)
		if( newVal != null && newVal.booleanValue() ) {
			// 
			getActiveSearchQuery().getRefineFields().put( "acceptedByCurrentUser", newVal ); //$NON-NLS-1$
		}
		else {
			getActiveSearchQuery().getRefineFields().remove( "acceptedByCurrentUser" ); //$NON-NLS-1$
		}
	}
	
	protected boolean isDateRangeSet( DateRange range ) {
		if( range == null ) {
			return false;
		}
		if( range.getRelativeRange() == null ) {
			return false;
		}
		// range is non empty if it isn't set to "All"
		boolean setToAll = range.getRelativeRange() == DateRange.FIXED && range.getFixedRange() == 0L;
		return !setToAll;
	}
	
	public String doSearch() {
		return getSearchBarControl().getControlBean().constructSearchQueryString();
	}

	public String getPortletResource( String key ) {
	    return (String)getActivePreferencesBean().getPortletResourcesProvider().getValue( key );
	}
	
	public void loadSearchQueryDefaults(ISearchQuery searchQuery) {
		super.loadSearchQueryDefaults(searchQuery);
		// assign default search query properties
		for (int i = 0; i < SEARCH_QUERY_PROPERTIES.length; i++) {
			String[] properties = SEARCH_QUERY_PROPERTIES[i];
			searchQuery.getRefineFields().put(properties[0], properties[1]);
		}
	}	
	
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};

	private transient caf.war.StudentTaskV2.studenttaskv2inboxbar.StudentTaskV2InboxBar studentTaskV2InboxBar = null;

	private transient caf.war.StudentTaskV2.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;

	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] {
		{"#{CreateErrorTag.authCredentials.authenticationMethod}", "1"},
		{"#{CreateErrorTag.authCredentials.requiresAuth}", "true"},
	};

	public static String[][] SEARCH_QUERY_PROPERTIES = new String[][] {{"studRefNum.field", "student_Data.studRefNum"},{"studRefNum.operator", "="},{"forenames.operator", "like"},{"forenames.field", "student_Data.forenames"},{"surname.field", "student_Data.surname"},{"surname.operator", "like"},{"instCode.field", "student_Data.instCode"},{"instCode.operator", "="},{"instName.operator", "like"},{"instName.field", "student_Data.instName"},{"crseCode.field", "student_Data.crseCode"},{"crseCode.operator", "="},{"crseName.operator", "like"},{"crseName.field", "student_Data.crseName"},{"nino.operator", "="},{"nino.field", "student_Data.nino"},{"slc_ref_no.operator", "="},{"slc_ref_no.field", "student_Data.slc_ref_no"},{"dob.operator", "="},{"dob.field", "student_Data.dob"},{"postCode.operator", "="},{"postCode.field", "student_Data.postCode"},{"dateDue.field", "task_Data.dateDue"},{"dateDue.operator", "="},{"dateReceived.field", "task_Data.dateReceived"},{"dateReceived.operator", "="},{"taskType.operator", "="},{"taskType.field", "task_Data.taskType"},{"taskstatus.operator", "="},{"taskstatus.field", "task_Data.status"},{"workQueue.field", "task_Data.workQueue"},{"workQueue.operator", "="},{"taskTypeDisplayLabel.operator", "="},{"taskTypeDisplayLabel.field", "task_Data.taskTypeDisplayLabel"},{"category.operator", "="},{"category.field", "task_Data.category"},{"categoryDisplayLabel.field", "task_Data.categoryDisplayLabel"},{"categoryDisplayLabel.operator", "="},
	};

	private transient caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getavailableworkqabyuserrole_wsd.GetAvailableWorkQsByUserRole_WSC getAvailableWorkQsByUserRole = null;

	private transient caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettasktypes.GetTaskTypes_WSC getTaskTypes = null;

	private transient caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettaskstatuses_wsd.GetTaskStatuses_WSC getTaskStatuses = null;

	private transient caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd.GetTaskTypeCategories_WSC getTaskTypeCategories = null;

	private static final String[][] GETAVAILABLEWORKQSBYUSERROLE_PROPERTY_BINDINGS = new String[][] {
		{"#{getAvailableWorkQsByUserRole.authCredentials.authenticationMethod}", "1"},
		{"#{getAvailableWorkQsByUserRole.authCredentials.requiresAuth}", "true"},
		{"#{getAvailableWorkQsByUserRole.autoRefresh}", "false"},
		{"#{getAvailableWorkQsByUserRole.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Task.WSD:getAvailableWorkQaByUserRole_WSD"},
		{"#{getAvailableWorkQsByUserRole.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getAvailableWorkQsByUserRole.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getAvailableWorkQsByUserRole.parameters.getAvailableWorkQsByUserRole.userId}", "#{facesContext.externalContext.userPrincipal.name}"},
	};

	private static final String[][] GETTASKTYPES_PROPERTY_BINDINGS = new String[][] {
		{"#{getTaskTypes.authCredentials.authenticationMethod}", "1"},
		{"#{getTaskTypes.authCredentials.requiresAuth}", "true"},
		{"#{getTaskTypes.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getTaskTypes.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getTaskTypes.autoRefresh}", "false"},
		{"#{getTaskTypes.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Task.WSD:getTaskTypes"},
	};

	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider categoriesByTaskTypeProvider = null;

	private static final String[][] CATEGORIESBYTASKTYPEPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{categoriesByTaskTypeProvider.rowVariable}", "categoriesByTaskType"},
		{"#{categoriesByTaskTypeProvider.valueBinding}", "#{categoriesByTaskType.categoryName}"},
		{"#{categoriesByTaskTypeProvider.labelBinding}", "#{categoriesByTaskType.categoryNameDisplayLabel}"},
		{"#{categoriesByTaskTypeProvider.array}", "#{StudentTaskV2InboxBarDefaultviewView.getTaskTypeCategories.result.categoriesByTaskType}"},
	};

	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider availableWorkQsProvider = null;

	private static final String[][] AVAILABLEWORKQSPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{AvailableWorkQsProvider.rowVariable}", "availableWorkQ"},
		{"#{AvailableWorkQsProvider.valueBinding}", "#{availableWorkQ}"},
		{"#{AvailableWorkQsProvider.labelBinding}", "#{availableWorkQ}"},
		{"#{AvailableWorkQsProvider.array}", "#{StudentTaskV2InboxBarDefaultviewView.getAvailableWorkQsByUserRole.result.availableWorkQs}"},
	};

	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider taskStatusesProvider = null;

	private static final String[][] TASKSTATUSESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{taskStatusesProvider.rowVariable}", "taskStatuse"},
		{"#{taskStatusesProvider.valueBinding}", "#{taskStatuse.value}"},
		{"#{taskStatusesProvider.labelBinding}", "#{taskStatuse.label}"},
		{"#{taskStatusesProvider.array}", "#{StudentTaskV2InboxBarDefaultviewView.getTaskStatuses.result.taskStatuses}"},
	};

	private transient com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider appTypesProvider = null;

	private static final String[][] APPTYPESPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{appTypesProvider.rowVariable}", "taskType"},
		{"#{appTypesProvider.valueBinding}", "#{taskType.value}"},
		{"#{appTypesProvider.labelBinding}", "#{taskType.label}"},
		{"#{appTypesProvider.array}", "#{StudentTaskV2InboxBarDefaultviewView.getTaskTypes.result.taskTypes}"},
	};

	private java.lang.String searchAndRefreshResultsScript;

	private java.lang.Boolean markForSearch;

	private static final String[][] GETTASKSTATUSES_PROPERTY_BINDINGS = new String[][] {
		{"#{getTaskStatuses.authCredentials.authenticationMethod}", "1"},
		{"#{getTaskStatuses.authCredentials.requiresAuth}", "true"},
		{"#{getTaskStatuses.authCredentials.password}", "#{environment[\"wsclient-password\"]}"},
		{"#{getTaskStatuses.authCredentials.userName}", "#{environment[\"wsclient-username\"]}"},
		{"#{getTaskStatuses.autoRefresh}", "false"},
		{"#{getTaskStatuses.endpointAddress}", "#{environment[\"wsclient-endpointAddress\"]}/ws/STEPS_UI_Student.Task.WSD:getTaskStatuses_WSD"},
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

	/**
	 * Initialise page
	 * This managed bean has request scope so a new bean should be initialised every time the page is requested.
	 * Therefore we can set taskType in the refine field search criteria here
	 */
	public String initialize() {
		try {
		    resolveDataBinding(INITIALIZE_PROPERTY_BINDINGS, null, "initialize", true, false);
		    
		    //Get the task type from the preference if necessary
		    String taskType = this.getTaskTypeForRefineFields();
		    //Update the refine fields with that value
		    if (taskType != null) {
		    	Map<String, Object> searchFields = this.getActiveSearchQuery().getRefineFields();
				searchFields.put("taskType", taskType);		
		    }
		    
		    String status = (String) this.getActiveSearchQuery().getRefineFields().get("taskstatus");
		    if (status == null || status.equalsIgnoreCase("Any")) {
				Map<String, Object> searchFields = this.getActiveSearchQuery().getRefineFields();
				searchFields.put("taskstatus", "Available");
			}
		    
		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;	
	}

	public caf.war.StudentTaskV2.studenttaskv2inboxbar.StudentTaskV2InboxBar getStudentTaskV2InboxBar()  {
		if (studentTaskV2InboxBar == null) {
		    studentTaskV2InboxBar = (caf.war.StudentTaskV2.studenttaskv2inboxbar.StudentTaskV2InboxBar)resolveExpression("#{StudentTaskV2InboxBar}");
		}
		return studentTaskV2InboxBar;
	}

	public caf.war.StudentTaskV2.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC getCreateErrorTag()  {
		if (createErrorTag == null) {
		    createErrorTag = (caf.war.StudentTaskV2.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC)resolveExpression("#{CreateErrorTag}");
		}
	
	    resolveDataBinding(CREATEERRORTAG_PROPERTY_BINDINGS, createErrorTag, "createErrorTag", false, false);
		return createErrorTag;
	}

	public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getavailableworkqabyuserrole_wsd.GetAvailableWorkQsByUserRole_WSC getGetAvailableWorkQsByUserRole()  {
		if (getAvailableWorkQsByUserRole == null) {
		    getAvailableWorkQsByUserRole = (caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getavailableworkqabyuserrole_wsd.GetAvailableWorkQsByUserRole_WSC)resolveExpression("#{GetAvailableWorkQsByUserRole}");
		}
	
	    resolveDataBinding(GETAVAILABLEWORKQSBYUSERROLE_PROPERTY_BINDINGS, getAvailableWorkQsByUserRole, "getAvailableWorkQsByUserRole", false, false);
		return getAvailableWorkQsByUserRole;
	}

	public void setGetAvailableWorkQsByUserRole(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.getavailableworkqabyuserrole_wsd.GetAvailableWorkQsByUserRole_WSC getAvailableWorkQsByUserRole)  {
		this.getAvailableWorkQsByUserRole = getAvailableWorkQsByUserRole;
	}

	public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettasktypes.GetTaskTypes_WSC getGetTaskTypes()  {
		if (getTaskTypes == null) {
		    getTaskTypes = (caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettasktypes.GetTaskTypes_WSC)resolveExpression("#{GetTaskTypes}");
		}
	
	    resolveDataBinding(GETTASKTYPES_PROPERTY_BINDINGS, getTaskTypes, "getTaskTypes", false, false);
		return getTaskTypes;
	}

	public void setGetTaskTypes(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettasktypes.GetTaskTypes_WSC getTaskTypes)  {
		this.getTaskTypes = getTaskTypes;
	}

	public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettaskstatuses_wsd.GetTaskStatuses_WSC getGetTaskStatuses()  {
		if (getTaskStatuses == null) {
		    getTaskStatuses = (caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettaskstatuses_wsd.GetTaskStatuses_WSC)resolveExpression("#{GetTaskStatuses}");
		}
	
	    resolveDataBinding(GETTASKSTATUSES_PROPERTY_BINDINGS, getTaskStatuses, "getTaskStatuses", false, false);
		return getTaskStatuses;
	}

	public void setGetTaskStatuses(caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettaskstatuses_wsd.GetTaskStatuses_WSC getTaskStatuses)  {
		this.getTaskStatuses = getTaskStatuses;
	}

	public caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd.GetTaskTypeCategories_WSC getGetTaskTypeCategories()  {
		if (getTaskTypeCategories == null) {
		    getTaskTypeCategories = (caf.war.StudentTaskV2.wsclient.steps_ui_student.task.wsd.gettasktypecategories_wsd.GetTaskTypeCategories_WSC)resolveExpression("#{GetTaskTypeCategories}");
		}
	
	    resolveDataBinding(GETTASKTYPECATEGORIES_PROPERTY_BINDINGS, getTaskTypeCategories, "getTaskTypeCategories", false, false);
		return getTaskTypeCategories;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getCategoriesByTaskTypeProvider()  {
		if (categoriesByTaskTypeProvider == null) {
		    categoriesByTaskTypeProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{CategoriesByTaskTypeProvider}");
		}
	
	    resolveDataBinding(CATEGORIESBYTASKTYPEPROVIDER_PROPERTY_BINDINGS, categoriesByTaskTypeProvider, "categoriesByTaskTypeProvider", false, false);
		return categoriesByTaskTypeProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getAvailableWorkQsProvider()  {
		if (availableWorkQsProvider == null) {
		    availableWorkQsProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{AvailableWorkQsProvider}");
		}
	
	    resolveDataBinding(AVAILABLEWORKQSPROVIDER_PROPERTY_BINDINGS, availableWorkQsProvider, "availableWorkQsProvider", false, false);
		return availableWorkQsProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getTaskStatusesProvider()  {
		if (taskStatusesProvider == null) {
		    taskStatusesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{TaskStatusesProvider}");
		}
	
	    resolveDataBinding(TASKSTATUSESPROVIDER_PROPERTY_BINDINGS, taskStatusesProvider, "taskStatusesProvider", false, false);
		return taskStatusesProvider;
	}

	public com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider getAppTypesProvider()  {
		if (appTypesProvider == null) {
		    appTypesProvider = (com.webmethods.caf.faces.data.object.BoundPropertiesSelectItemGroupProvider)resolveExpression("#{AppTypesProvider}");
		}
	
	    resolveDataBinding(APPTYPESPROVIDER_PROPERTY_BINDINGS, appTypesProvider, "appTypesProvider", false, false);
		return appTypesProvider;
	}

	public java.lang.String getSearchAndRefreshResultsScript()  {
		
		return searchAndRefreshResultsScript;
	}

	public void setSearchAndRefreshResultsScript(java.lang.String searchAndRefreshResultsScript)  {
		this.searchAndRefreshResultsScript = searchAndRefreshResultsScript;
	}
	
	/**
	 * This method sends to upper case all search fields so that the caseworker can
	 * input search criteria without having to consider case
	 * THIS IS NOW ACTIONED ON CLIENT-SIDE BY JAVASCRIPT ON EACH INPUT
	 */
	//@SuppressWarnings("unchecked")
	/**@Override
	protected void beforeInvokeApplication() {
		super.beforeInvokeApplication();
		
		Map<String, Object> searchFields = this.getActiveSearchQuery().getRefineFields();
		Set<?> entries = searchFields.entrySet();
		Iterator<?> iter = entries.iterator();
		while(iter.hasNext())
		{
			Map.Entry entry = (Map.Entry)iter.next();
			Object key = entry.getKey();
			Object value = entry.getValue();
			//Exclude operator and field keys and also status which is case sensitive task data
			if(key.toString().indexOf(".operator") == -1 && key.toString().indexOf(".field") == -1 && !key.toString().equalsIgnoreCase("taskStatus")) {
				searchFields.put(value.toString().toUpperCase(), key);				
			}
		}
	}*/
	
	/**
	 * This method is used as a stage for populating the client side script to perform a search if the request came from
	 * the navigation bar
	 */
	@Override
	protected void beforeRenderResponse() {
		super.beforeRenderResponse();
		this.getGetTaskStatuses().refresh();
		this.getGetTaskTypes().refresh();
		this.getGetAvailableWorkQsByUserRole().refresh();
		//Refresh the Category By Task Type WSC for the drop down on the Inbox Bar portlet
		try {
			String taskType = this.getStudentTaskV2InboxBar().getTaskType();
			this.getGetTaskTypeCategories().getParameters().getGetCategoriesByTaskType().setTaskType(taskType);			
			this.getGetTaskTypeCategories().refresh();
		}
		catch(Exception ex)	{
			log("Exception in StudentTaskV2InboxBarDefaultviewView.java");
			log(ex.toString());
		}
		
		//If Mark For Search is true the request for the page came from the navigation bar so we need
		//to invoke a search from the client side so that the task type preference is used in the search
		//criteria and the search results are appropriately filtered.
		if(this.getMarkForSearch())	{
			// doSearch can be used now
			doSearch();
			//this.createSearchAndRefreshResultsScript();		
		}
	}


	/**
	 * Action method
	 * This method creates the script which invokes a search from the client side so that the task type preference
	 * is used in the search criteria.  It is used in the beforeRenderResponse method
	 * 
	 */
	public void createSearchAndRefreshResultsScript() {
		String taskResultsPortletAlias = null;
		String scriptString = "";
		
		//Get the alias of the search results portlet from the preference
		try {
			taskResultsPortletAlias = this.getStudentTaskV2InboxBar().getTaskResultsPortletAlias();
		} catch (Exception ex) {
			log("Exception in StudentTaskV2InboxBarDefaultviewView.createSearchAndRefreshResultsScript()");
			log(ex.toString());
		}
		//If the preference exists construct the script string
		if(taskResultsPortletAlias != null && taskResultsPortletAlias.length() > 0)	{
			
		    scriptString = "Event.observe( window, 'load', function() {"+
	    		"var doSearchHiddenCommand = CAF.model(\"" + this.getClientIds().getValue("doSearchHiddenCommand") + "\");"+
	    		"if(doSearchHiddenCommand!=null){doSearchHiddenCommand.go();}" +
	    		"var refreshPanel = CAF.model(\"" + this.getClientIds().getValue((taskResultsPortletAlias) + "#searchResultsForm:refreshPanel").toString() + "\");" +
		    	"if(refreshPanel!=null){refreshPanel.refresh();}" +		    
	    		"})";
		}
		//Set the searchAndRefreshResultsScript property to the scriptString
		this.setSearchAndRefreshResultsScript(scriptString);
	    
	}
	
	/**
	 * This method returns the taskType search criteria required from the taskType preference.
	 * @return String
	 */
	//@SuppressWarnings("static-access")
	private String getTaskTypeForRefineFields() {
		String taskType = null;

		// Get the taskType preference if any
		try {
			taskType = this.getStudentTaskV2InboxBar().getTaskType();
			
		} catch (Exception ex) {
			log("Exception in StudentTaskV2InboxBarDefaultviewView.getTaskTypeForRefineFields()");
			log(ex.toString());
		}

		// Get the request source. This will be a value of "NAVIGATIONBAR" if the request for the page came from the navigation bar
		HttpServletRequest request = (HttpServletRequest) this.getFacesContext().getExternalContext().getRequest();
		String requestSource = request.getParameter("requestSource");
		
		// or "STUDENTTASKVIEW" if it came from the task view
		if (requestSource == null) {
			String source = "";
			IContext context = null;
			try {
				context = ContextFactory.acquireContext(false);
				source = (String) context.getAttribute("requestSourceAtt", IContext.SCOPE_SESSION);
				if ("STUDENTTASKVIEW".equalsIgnoreCase(source)) {
					requestSource = source;
					// reset the attribute
					context.setAttribute("requestSourceAtt", "", IContext.SCOPE_SESSION);
					this.setMarkForSearch(true);
					return "";
				}
			} catch (PortalException e) {
				log("Portal Exception: " + e);
			}
		}
		
		// If the request has come from the navigation bar set the task type to the TaskType preference
		if (requestSource != null && (requestSource.equalsIgnoreCase("NAVIGATIONBAR")) 
				&& taskType != null && !taskType.equalsIgnoreCase("NOTSPECIFIED")
				&& taskType.length() > 0) {
			// If the TaskType preference value is NOT "NOTSPECIFIED" the request has come for a specific task type so use the TaskType preference
			// Also mark the request for a search to be requested from client on page load. This makes sure search results are always as requested
			this.setMarkForSearch(true);
			return taskType.toUpperCase();
		}
		// If the TaskType preference value is "NOTSPECIFIED" the request has come from the navigation bar for all task types so return a zero length String
		// Also mark the request for a search to be requested from client on page load. This makes sure search results are always as requested
		else if (requestSource != null && (requestSource.equalsIgnoreCase("NAVIGATIONBAR")) 
				&& taskType != null && taskType.equalsIgnoreCase("NOTSPECIFIED")) {
			this.setMarkForSearch(true);
			return "";
		}
		// If request comes from login
		else if (requestSource == null && taskType.equalsIgnoreCase("LOGIN")) {
			// After login change task type
			try {
				this.getStudentTaskV2InboxBar().setTaskType("");
			} catch (Exception e) {
				log("Exception in getStudentIndexedTaskInboxBar().setTaskType()");
				log(e.toString());
			}
			this.setMarkForSearch(true);
			return "";
		}
		
		// Otherwise return null so the task type chosen in the dropdown can be used as search criteria.
		// Also mark the request so a search is not requested from client on page load as the request wasn't made from the navigation bar
		else {
			//this.setInitialised(true);
			try {
				this.getStudentTaskV2InboxBar().setHeaderTitle(getStudentTaskV2InboxBar().getHeaderTitle());
			} catch (Exception e) {
				log(e);
			}
			this.setMarkForSearch(false);
			return null;
		}
	}

	public java.lang.Boolean getMarkForSearch()  {
		
		return markForSearch;
	}

	public void setMarkForSearch(java.lang.Boolean markForSearch)  {
		this.markForSearch = markForSearch;
	}

	
	
}