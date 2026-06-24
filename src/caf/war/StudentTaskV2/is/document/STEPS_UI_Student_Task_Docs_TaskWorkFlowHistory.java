package caf.war.StudentTaskV2.is.document;

 import java.io.Serializable;

/**
 * IS document wrapper
 */
public  class STEPS_UI_Student_Task_Docs_TaskWorkFlowHistory extends java.lang.Object implements Serializable {

	
	private static final long serialVersionUID = 1L;
	// IS Document type used to generate this class
	public static final String DOCUMENT_TYPE = "STEPS_UI_Student.Task.Docs:TaskWorkFlowHistory";
	private java.lang.String user;
	private java.lang.String date;
	private java.lang.String task_id;
	private java.lang.String task_type;
	private java.lang.String action;
	public static String[][] FIELD_NAMES = new String[][] {{"user", "user"},{"date", "date"},{"task_id", "task_id"},{"task_type", "task_type"},{"action", "action"},{"client", "client"},
	};
	private java.lang.String client;

	// Used by Designer to access the source document.
	 @SuppressWarnings("unused")
	
 
	
	public STEPS_UI_Student_Task_Docs_TaskWorkFlowHistory() {
	}

	public java.lang.String getUser()  {
		
		return user;
	}

	public void setUser(java.lang.String user)  {
		this.user = user;
	}

	public java.lang.String getDate()  {
		
		return date;
	}

	public void setDate(java.lang.String date)  {
		this.date = date;
	}

	public java.lang.String getTask_id()  {
		
		return task_id;
	}

	public void setTask_id(java.lang.String task_id)  {
		this.task_id = task_id;
	}

	public java.lang.String getTask_type()  {
		
		return task_type;
	}

	public void setTask_type(java.lang.String task_type)  {
		this.task_type = task_type;
	}

	public java.lang.String getAction()  {
		
		return action;
	}

	public void setAction(java.lang.String action)  {
		this.action = action;
	}

	public java.lang.String getClient()  {
		
		return client;
	}

	public void setClient(java.lang.String client)  {
		this.client = client;
	}
	
	

}