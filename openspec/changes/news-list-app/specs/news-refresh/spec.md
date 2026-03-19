## ADDED Requirements

### Requirement: Pull-to-refresh
The system SHALL support pull-to-refresh gesture to reload news articles.

#### Scenario: Refresh news feed
- **WHEN** user pulls down on the news list
- **THEN** system fetches latest news and updates the list

#### Scenario: Loading indicator during refresh
- **WHEN** refresh is in progress
- **THEN** system displays a loading indicator
