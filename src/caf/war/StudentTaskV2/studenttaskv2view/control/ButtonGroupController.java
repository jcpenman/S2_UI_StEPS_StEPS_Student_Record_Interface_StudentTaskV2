package caf.war.StudentTaskV2.studenttaskv2view.control;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.webmethods.caf.faces.annotations.ExpireWithPageFlow;

import caf.war.StudentTaskV2.studenttaskv2view.TaskAttributes;

import com.webmethods.caf.faces.annotations.DTManagedBean;
import com.webmethods.caf.faces.annotations.BeanType;

/**
 * This bean is responsible for determining which buttons should be enabled/disabled or rendered/hidden
 * @author BSU-User
 *
 */
@ManagedBean(name = "ButtonGroupController")
@SessionScoped
@ExpireWithPageFlow
@DTManagedBean(beanType = BeanType.DEFAULT)
public class ButtonGroupController extends com.webmethods.caf.faces.bean.BaseFacesSessionBean {
	
	private transient caf.war.StudentTaskV2.studenttaskv2view.control.InfoButtonGroup infoButtonGroup = null;
	private static final String[][] INFOBUTTONGROUP_PROPERTY_BINDINGS = new String[][] {
	};
	private transient caf.war.StudentTaskV2.studenttaskv2view.control.GenericControlButtonGroup genericControlButtonGroup = null;
	private static final String[][] GENERICCONTROLBUTTONGROUP_PROPERTY_BINDINGS = new String[][] {
	};
	private transient caf.war.StudentTaskV2.studenttaskv2view.control.QaControlButtonGroup qaControlButtonGroup = null;
	private static final String[][] QACONTROLBUTTONGROUP_PROPERTY_BINDINGS = new String[][] {
	};
	private transient caf.war.StudentTaskV2.studenttaskv2view.control.ReassignButtonGroup reassignButtonGroup = null;
	private static final String[][] REASSIGNBUTTONGROUP_PROPERTY_BINDINGS = new String[][] {
	};
	private transient caf.war.StudentTaskV2.studenttaskv2view.control.ChangeTaskTypeButtonGroup changeTaskTypeButtonGroup = null;
	private static final String[][] CHANGETASKTYPEBUTTONGROUP_PROPERTY_BINDINGS = new String[][] {
	};


	/**
     * This method reverts the values of the bean back to default values and propogates the action
     * to any child beans. Please note, the FacesContext is not valid for this function 
     */
    protected void release() {
    	this.getInfoButtonGroup().release();
    	this.getGenericControlButtonGroup().release();
    	this.getQaControlButtonGroup().release();
    	this.getReassignButtonGroup().release();
    	this.getChangeTaskTypeButtonGroup().release();

    
    };
    
	public void resetButtonGroups() {
	    this.release();
	    
	}

	public caf.war.StudentTaskV2.studenttaskv2view.control.InfoButtonGroup getInfoButtonGroup()  {
		if (infoButtonGroup == null) {
		    infoButtonGroup = (caf.war.StudentTaskV2.studenttaskv2view.control.InfoButtonGroup)resolveExpression("#{InfoButtonGroup}");
		}
	
	    resolveDataBinding(INFOBUTTONGROUP_PROPERTY_BINDINGS, infoButtonGroup, "infoButtonGroup", false, false);
		return infoButtonGroup;
	}

	public caf.war.StudentTaskV2.studenttaskv2view.control.GenericControlButtonGroup getGenericControlButtonGroup()  {
		if (genericControlButtonGroup == null) {
		    genericControlButtonGroup = (caf.war.StudentTaskV2.studenttaskv2view.control.GenericControlButtonGroup)resolveExpression("#{GenericControlButtonGroup}");
		}
	
	    resolveDataBinding(GENERICCONTROLBUTTONGROUP_PROPERTY_BINDINGS, genericControlButtonGroup, "genericControlButtonGroup", false, false);
		return genericControlButtonGroup;
	}

	public caf.war.StudentTaskV2.studenttaskv2view.control.QaControlButtonGroup getQaControlButtonGroup()  {
		if (qaControlButtonGroup == null) {
		    qaControlButtonGroup = (caf.war.StudentTaskV2.studenttaskv2view.control.QaControlButtonGroup)resolveExpression("#{QaControlButtonGroup}");
		}
	
	    resolveDataBinding(QACONTROLBUTTONGROUP_PROPERTY_BINDINGS, qaControlButtonGroup, "qaControlButtonGroup", false, false);
		return qaControlButtonGroup;
	}

	public caf.war.StudentTaskV2.studenttaskv2view.control.ReassignButtonGroup getReassignButtonGroup()  {
		if (reassignButtonGroup == null) {
		    reassignButtonGroup = (caf.war.StudentTaskV2.studenttaskv2view.control.ReassignButtonGroup)resolveExpression("#{ReassignButtonGroup}");
		}
	
	    resolveDataBinding(REASSIGNBUTTONGROUP_PROPERTY_BINDINGS, reassignButtonGroup, "reassignButtonGroup", false, false);
		return reassignButtonGroup;
	}

	public caf.war.StudentTaskV2.studenttaskv2view.control.ChangeTaskTypeButtonGroup getChangeTaskTypeButtonGroup()  {
		if (changeTaskTypeButtonGroup == null) {
		    changeTaskTypeButtonGroup = (caf.war.StudentTaskV2.studenttaskv2view.control.ChangeTaskTypeButtonGroup)resolveExpression("#{ChangeTaskTypeButtonGroup}");
		}
	
	    resolveDataBinding(CHANGETASKTYPEBUTTONGROUP_PROPERTY_BINDINGS, changeTaskTypeButtonGroup, "changeTaskTypeButtonGroup", false, false);
		return changeTaskTypeButtonGroup;
	};
	
	/**
	 * This button updates the button groups depending on the task attributes and edit mode status
	 * @param taskAttributes
	 * @param editMode
	 */
	public void updateButtonGroups(TaskAttributes taskAttributes, Boolean editMode) {
		this.updateInfoButtonGroup(taskAttributes, editMode);
		this.updateGenericControlButtonGroup(taskAttributes, editMode);
		this.updateQaControlButtonGroup(taskAttributes, editMode);
		this.updateReassignButtonGroup(taskAttributes, editMode);
		this.updateChangeTaskTypeButtonGroup(taskAttributes, editMode);
	}
	/**
	 * This button updates the Info button group depending on the task attributes and edit mode status
	 * @param taskAttributes
	 * @param editMode
	 */
	private void updateInfoButtonGroup(TaskAttributes taskAttributes, Boolean editMode) {
		boolean isQAUser = this.getFacesContext().getExternalContext().isUserInRole("STEPSQARole");
		this.getInfoButtonGroup().getDisplayMessages().setDisabled(false);
		this.getInfoButtonGroup().getDisplayMessages().setRendered(taskAttributes.getIsApplicationTask());
		this.getInfoButtonGroup().getWorkflowHistory().setDisabled(taskAttributes.getIsMyQaId());
		this.getInfoButtonGroup().getWorkflowHistory().setRendered(isQAUser);
	}
	/**
	 * This button updates the generic button group depending on the task attributes and edit mode status
	 * @param taskAttributes
	 * @param editMode
	 */
	private void updateGenericControlButtonGroup(TaskAttributes taskAttributes, Boolean editMode) {
		this.getGenericControlButtonGroup().getUpdateWorkItemCategory().setDisabled(taskAttributes.getIsMyQaId() || taskAttributes.getIsAdHocTask());
		this.getGenericControlButtonGroup().getUpdateWorkItemCategory().setRendered(!taskAttributes.getIsAdHocTask());
		this.getGenericControlButtonGroup().getSaveForLater().setDisabled(taskAttributes.getIsMyQaId());
		this.getGenericControlButtonGroup().getSaveForLater().setRendered(true);
		this.getGenericControlButtonGroup().getRelocateToWorkQueue().setDisabled(!editMode);
		this.getGenericControlButtonGroup().getRelocateToWorkQueue().setRendered(!taskAttributes.getIsAdHocTask() && taskAttributes.getIsAssignedToNonCaseworkRole());
		this.getGenericControlButtonGroup().getReturnToWorkflow().setDisabled(taskAttributes.getIsAdHocReworkTask() || !taskAttributes.getIsReleasableAndPendable() || !editMode);
		this.getGenericControlButtonGroup().getReturnToWorkflow().setRendered(true);
		this.getGenericControlButtonGroup().getPend().setDisabled(taskAttributes.getIsAdHocReworkTask() || !taskAttributes.getIsReleasableAndPendable() || taskAttributes.getIsMyQaId() || !editMode);
		this.getGenericControlButtonGroup().getPend().setRendered(true);
		this.getGenericControlButtonGroup().getComplete().setDisabled(taskAttributes.getIsAssignedToNonCaseworkRole() || !editMode || this.getFacesContext().getExternalContext().isUserInRole("SupportAllRoles"));
		this.getGenericControlButtonGroup().getComplete().setRendered(!taskAttributes.getIsQATask());
	}
	/**
	 * This button updates the QA control button group depending on the task attributes and edit mode status
	 * @param taskAttributes
	 * @param editMode
	 */
	private void updateQaControlButtonGroup(TaskAttributes taskAttributes, Boolean editMode) {
		boolean isQAUser = this.getFacesContext().getExternalContext().isUserInRole("STEPSQARole");
		boolean myQA = taskAttributes.getIsMyQaId();
		this.getQaControlButtonGroup().getPass().setDisabled(myQA);
		this.getQaControlButtonGroup().getPass().setRendered(taskAttributes.getIsQATask() && isQAUser);
		this.getQaControlButtonGroup().getFail_ReturnToUser().setDisabled(myQA);
		this.getQaControlButtonGroup().getFail_ReturnToUser().setRendered(taskAttributes.getIsQATask() && isQAUser);
		this.getQaControlButtonGroup().getFail_Progress().setDisabled(myQA);
		this.getQaControlButtonGroup().getFail_Progress().setRendered(taskAttributes.getIsQATask() && isQAUser);
	}
	/**
	 * This button updates the reassignment button group depending on the task attributes and edit mode status
	 * @param taskAttributes
	 * @param editMode
	 */
	private void updateReassignButtonGroup(TaskAttributes taskAttributes, Boolean editMode) {
		this.getReassignButtonGroup().getReassignToUser().setDisabled(!taskAttributes.getIsReassignableToUser());
		this.getReassignButtonGroup().getReassignToUser().setRendered(taskAttributes.getIsReassignableToUser() && !taskAttributes.getIsAdHocReworkTask() && !taskAttributes.getIsQATask());
		this.getReassignButtonGroup().getReassignToWorkQueue().setDisabled(taskAttributes.getIsNMSBTask() || taskAttributes.getIsDSATask() || taskAttributes.getIsAdHocTask() || taskAttributes.getIsAssignedToNonCaseworkRole() || taskAttributes.getIsMyQaId());
		this.getReassignButtonGroup().getReassignToWorkQueue().setRendered(!taskAttributes.getIsQATask());
		this.getReassignButtonGroup().getReassignToTeamLeader().setDisabled(false);
		this.getReassignButtonGroup().getReassignToTeamLeader().setRendered(!taskAttributes.getIsQATask());
		
	}
	/**
	 * This button updates the change task type button group depending on the task attributes and edit mode status
	 * @param taskAttributes
	 * @param editMode
	 */
	private void updateChangeTaskTypeButtonGroup(TaskAttributes taskAttributes, Boolean editMode) {
		boolean isCaseworker = this.getFacesContext().getExternalContext().isUserInRole("STEPSCWRole");
		boolean isNotQAOrRework = (!taskAttributes.getIsInQA() && !taskAttributes.getIsAdHocReworkTask());
		boolean isChangable = isCaseworker && isNotQAOrRework && !taskAttributes.getIsAssignedToNonCaseworkRole();
		this.getChangeTaskTypeButtonGroup().getChangeToStudApp().setDisabled(false);
		this.getChangeTaskTypeButtonGroup().getChangeToStudApp().setRendered(isChangable && (taskAttributes.getIsApplicationTask() && taskAttributes.getIsNMSBTask()));
		this.getChangeTaskTypeButtonGroup().getChangeToNMSBApp().setDisabled(false);
		this.getChangeTaskTypeButtonGroup().getChangeToNMSBApp().setRendered(isChangable &&(taskAttributes.getIsApplicationTask() && !taskAttributes.getIsNMSBTask() && !taskAttributes.getIsMSLTask()));
		this.getChangeTaskTypeButtonGroup().getChangeToDSACorres().setDisabled(false);
		this.getChangeTaskTypeButtonGroup().getChangeToDSACorres().setRendered(isChangable &&(taskAttributes.getIsCorrespondenceTask() && !taskAttributes.getIsDSATask()));
		this.getChangeTaskTypeButtonGroup().getChangeToStudentCorres().setDisabled(false);
		this.getChangeTaskTypeButtonGroup().getChangeToStudentCorres().setRendered(isChangable &&(taskAttributes.getIsCorrespondenceTask() && taskAttributes.getIsDSATask()));
	}
}