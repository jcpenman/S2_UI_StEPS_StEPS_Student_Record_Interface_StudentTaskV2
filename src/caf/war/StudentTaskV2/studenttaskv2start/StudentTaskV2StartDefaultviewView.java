/**
 * 
 */
package caf.war.StudentTaskV2.studenttaskv2start;

/**
 * @author BSU-User
 *
 */

import javax.faces.application.FacesMessage;
import java.text.MessageFormat;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;



@ManagedBean(name = "StudentTaskV2StartDefaultviewView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "StudentTaskV2Start/default", beanType = BeanType.PAGE)
public class StudentTaskV2StartDefaultviewView extends com.webmethods.caf.faces.bean.task.BaseTaskStartPageBean {


	
	
	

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
	
	
    
	public String getPortletResource( String key ) {
	    return (String)getActivePreferencesBean().getPortletResourcesProvider().getValue( key );
	}

    /**
     * Queue new task. 
     * If successful adds INFO message to the faces context.
     * If failed adds error messages to the faces context.
     */
	public String queueNewTask() {
		try {
			// do the work
			getStudentTaskV21().queueNewTask();

			
			
			
				
			
			String msgHeader = getPortletResource("start.task.pagebean.task.start.msg");//"The new task has been successfully started"; 
			String taskIdStr = getPortletResource("start.task.pagebean.task.is.msg");
			String msgText = MessageFormat.format( taskIdStr, new Object[] {getStudentTaskV21().getTaskID()}); 
			getFacesContext().addMessage(null, new FacesMessage(
				FacesMessage.SEVERITY_INFO, 
				msgHeader, 
				 msgText));
		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;	
	}
	
   /**
	 * Go to the URL specified by the 'returnURL' preference
	 */
	public String doReturnURL() {
		try {
			// just redirect to return (finish) url
			String returnURL = (String)getStudentTaskV2Start().getReturnUrl();
			if (returnURL != null && returnURL.length() > 0) {
				getFacesContext().getExternalContext().redirect(returnURL);
			}
		} catch (Exception e) {
			error(e);
			log(e);
		}
		return null;
	}
	
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
	};
	private transient caf.war.StudentTaskV2.studenttaskv2start.StudentTaskV2Start studentTaskV2Start = null;
	private caf.war.StudentTaskV2.taskclient.StudentTaskV21 studentTaskV21 = null;
	private static final String[][] STUDENTTASKV21_PROPERTY_BINDINGS = new String[][] {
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



	public caf.war.StudentTaskV2.studenttaskv2start.StudentTaskV2Start getStudentTaskV2Start()  {
		if (studentTaskV2Start == null) {
		    studentTaskV2Start = (caf.war.StudentTaskV2.studenttaskv2start.StudentTaskV2Start)resolveExpression("#{StudentTaskV2Start}");
		}
		return studentTaskV2Start;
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