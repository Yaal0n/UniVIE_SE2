package organization;

public interface OrganizationComponent {
	void add(OrganizationComponent member);
	void remove(OrganizationComponent member);
	OrganizationComponent getOrganizationComponent(int memberIndex);
	String getName();
}
