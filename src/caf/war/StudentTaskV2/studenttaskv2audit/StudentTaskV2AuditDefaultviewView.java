/**
 * 
 */
package caf.war.StudentTaskV2.studenttaskv2audit;

/**
 * @author BSU-User
 *
 */

import com.webmethods.caf.common.StringTools;
import com.webmethods.caf.faces.data.task.TaskDisplayProvider;
import com.webmethods.caf.faces.data.object.ListTableContentProvider;
import com.webmethods.caf.faces.data.task.ITaskAudit;
import com.webmethods.caf.faces.data.task.TaskAuditDisplayProvider;
import java.util.Arrays;
import java.util.List;

import com.webmethods.caf.faces.data.task.impl.TaskAuditContentProvider;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;
import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

@ManagedBean(name = "StudentTaskV2AuditDefaultviewView")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(displayName = "StudentTaskV2Audit/default", beanType = BeanType.PAGE)
public class StudentTaskV2AuditDefaultviewView extends com.webmethods.caf.faces.bean.task.BaseTaskDetailsPageBean {


	private static final long serialVersionUID = 1L;
	// portlet initialization bindings
	private static final String[][] INITIALIZE_PROPERTY_BINDINGS = new String[][] {
		{"#{StudentTaskV21.reset}", null}
	};



	// binding the Task Display Provider to the current taskID stored in the portlet bean
	private TaskDisplayProvider taskDisplayProvider = null;
	private static final String[][] TASKDISPLAYPROVIDER_PROPERTY_BINDINGS = new String[][] { {
			"#{TaskDisplayProvider.taskID}", "#{StudentTaskV2Audit.taskID}" }, };

	// Task Audit Display provider bindings, aligns to current audit record
	private TaskAuditDisplayProvider taskAuditDisplayProvider = null;
	private static final String[][] TASKAUDITDISPLAYPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{TaskAuditDisplayProvider.taskAudit}", "#{StudentTaskV2AuditDefaultviewView.taskAuditListProvider.currentRow}"}, //$NON-NLS-1$ //$NON-NLS-2$
	};

	// Task Audit list provider that wraps the audit records retrieved by the 'getTaskAuditList' method of this bean
	private ListTableContentProvider taskAuditListProvider = null;
	private static final String[][] TASKAUDITLISTPROVIDER_PROPERTY_BINDINGS = new String[][] {
		{"#{TaskAuditListProvider.rowVariable}", "row"}, //$NON-NLS-1$ //$NON-NLS-2$
		{"#{TaskAuditListProvider.list}", "#{StudentTaskV2AuditDefaultviewView.taskAuditList}"}, //$NON-NLS-1$ //$NON-NLS-2$
	};
	private transient caf.war.StudentTaskV2.studenttaskv2audit.StudentTaskV2Audit studentTaskV2Audit = null;
	private caf.war.StudentTaskV2.taskclient.StudentTaskV21 studentTaskV21 = null;
	private static final String[][] STUDENTTASKV21_PROPERTY_BINDINGS = new String[][] {
		{"#{StudentTaskV21.taskID}", "#{StudentTaskV2Audit.taskID}"},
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
	 * Get the Task Display Provider aligned to the TaskID stored in the portlet bean (passed via the portlet URL)
	 */
	public TaskDisplayProvider getTaskDisplayProvider()  {
		if (taskDisplayProvider == null) {
		    taskDisplayProvider = (TaskDisplayProvider)resolveExpression("#{TaskDisplayProvider}"); //$NON-NLS-1$
		}
	    resolveDataBinding(TASKDISPLAYPROVIDER_PROPERTY_BINDINGS, taskDisplayProvider, "taskDisplayProvider", false, false); //$NON-NLS-1$
		return taskDisplayProvider;
	}


	/*
	 * Get the Task Audit Display Provider aligned to the current audit table row
	 */
	public TaskAuditDisplayProvider getTaskAuditDisplayProvider()  {
		if (taskAuditDisplayProvider == null) {
		    taskAuditDisplayProvider = (TaskAuditDisplayProvider)resolveExpression("#{TaskAuditDisplayProvider}"); //$NON-NLS-1$
		}
	    resolveDataBinding(TASKAUDITDISPLAYPROVIDER_PROPERTY_BINDINGS, taskAuditDisplayProvider, "taskAuditDisplayProvider", true, false); //$NON-NLS-1$
		return taskAuditDisplayProvider;
	}
	
	/*
	 * Retrieve a list of ITaskAudit audit entries for this current task, for display in the portlet table
	 */
	public List<?> getTaskAuditList() throws Exception 
    {
    	TaskAuditContentProvider tacp = new TaskAuditContentProvider();
    	tacp.setTaskID( getStudentTaskV2Audit().getTaskID() ) ;
        
    	Object[] auditEntryArray = tacp.getArray();
        return Arrays.asList( auditEntryArray );
    }
    
    	public ListTableContentProvider getTaskAuditListProvider()  {
		if (taskAuditListProvider == null) {
		    taskAuditListProvider = (ListTableContentProvider)resolveExpression("#{TaskAuditListProvider}"); //$NON-NLS-1$
		}
	
	    resolveDataBinding(TASKAUDITLISTPROVIDER_PROPERTY_BINDINGS, taskAuditListProvider, "taskAuditListProvider", false, false); //$NON-NLS-1$
		return taskAuditListProvider;
	}
	
	
	 /*
	  * Action handler for the rollback button
	  */
	 public String cmdRollbackTask() throws Exception
	 {
		ListTableContentProvider auditListProvider = getTaskAuditListProvider();
		Object obj = auditListProvider.getCurrentRow();
		if( obj != null && obj instanceof ITaskAudit ) {
			ITaskAudit taskAudit = (ITaskAudit)obj;
	    	
			// get an audit content provider and align on our current task ID
			TaskAuditContentProvider auditContentProvider = new TaskAuditContentProvider();
	    	auditContentProvider.setTaskID( getStudentTaskV2Audit().getTaskID() ) ;
	    	auditContentProvider.rollback( taskAudit.getAuditID() );
		}
	    return null;
	 }
	 
	 	/**
	 * Action Event Handler for 'Return' button
	 */
	public String commandReturn_action() throws Exception {
		String finishURL = getStudentTaskV2Audit().getFinishUrl();
		if( StringTools.notEmpty( finishURL ) ) {
			getFacesContext().getExternalContext().redirect(finishURL);
		}
	    return null;
	}

		public caf.war.StudentTaskV2.studenttaskv2audit.StudentTaskV2Audit getStudentTaskV2Audit()  {
			if (studentTaskV2Audit == null) {
			    studentTaskV2Audit = (caf.war.StudentTaskV2.studenttaskv2audit.StudentTaskV2Audit)resolveExpression("#{StudentTaskV2Audit}");
			}
			return studentTaskV2Audit;
		}

		public caf.war.StudentTaskV2.taskclient.StudentTaskV21 getStudentTaskV21()  {
			if (studentTaskV21 == null) {
			    studentTaskV21 = (caf.war.StudentTaskV2.taskclient.StudentTaskV21)resolveExpression("#{StudentTaskV21}");
			}
		
		    resolveDataBinding(STUDENTTASKV21_PROPERTY_BINDINGS, studentTaskV21, "studentTaskV21", false, false);
			return studentTaskV21;
		}
	 

}