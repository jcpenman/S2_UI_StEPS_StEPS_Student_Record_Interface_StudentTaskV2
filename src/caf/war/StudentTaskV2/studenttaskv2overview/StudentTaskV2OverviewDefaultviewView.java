/**
 * 
 */
package caf.war.StudentTaskV2.studenttaskv2overview;

/**
 * @author BSU-User
 *
 */

import com.webmethods.caf.faces.data.task.TaskDisplayProvider;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "StudentTaskV2OverviewDefaultviewView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "StudentTaskV2Overview/default", beanType = BeanType.PAGE)
public class StudentTaskV2OverviewDefaultviewView extends com.webmethods.caf.faces.bean.BasePageBean {


	private static final long serialVersionUID = 1L;
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
//		{"#{activePreferencesBean.currentTab}", "TaskData"},
	};
	
	// binding the Task Display Provider to the current taskID (passed to the Portlet Bean via the URL)
	private TaskDisplayProvider taskDisplayProvider = null;
	private static final String[][] TASKDISPLAYPROVIDER_PROPERTY_BINDINGS = new String[][] { {
			"#{TaskDisplayProvider.taskID}", "#{StudentTaskV2Overview.taskID}" }, };
	private transient caf.war.StudentTaskV2.studenttaskv2overview.StudentTaskV2Overview studentTaskV2Overview = null;
	private caf.war.StudentTaskV2.taskclient.StudentTaskV21 studentTaskV21 = null;
	private static final String[][] STUDENTTASKV21_PROPERTY_BINDINGS = new String[][] {
		{"#{StudentTaskV21.taskID}", "#{StudentTaskV2Overview.taskID}"},
	};
	private transient caf.war.StudentTaskV2.wsclient.steps_ui_common.wsd.sharedmessaging.createerrortag_wsd.CreateErrorTag_WSC createErrorTag = null;
	private static final String[][] CREATEERRORTAG_PROPERTY_BINDINGS = new String[][] {
		{"#{CreateErrorTag.authCredentials.authenticationMethod}", "1"},
		{"#{CreateErrorTag.authCredentials.requiresAuth}", "true"},
	};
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

	/*
	 * Get the Task Display Provider for the current taskID
	 */
	public TaskDisplayProvider getTaskDisplayProvider() {
		if (taskDisplayProvider == null) {
			taskDisplayProvider = (TaskDisplayProvider) resolveExpression("#{TaskDisplayProvider}");
		}
		resolveDataBinding(TASKDISPLAYPROVIDER_PROPERTY_BINDINGS,
				taskDisplayProvider, "taskDisplayProvider", false, false);
		return taskDisplayProvider;
	}

	public caf.war.StudentTaskV2.studenttaskv2overview.StudentTaskV2Overview getStudentTaskV2Overview()  {
		if (studentTaskV2Overview == null) {
		    studentTaskV2Overview = (caf.war.StudentTaskV2.studenttaskv2overview.StudentTaskV2Overview)resolveExpression("#{StudentTaskV2Overview}");
		}
		return studentTaskV2Overview;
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

	

}