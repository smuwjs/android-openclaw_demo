## ADDED Requirements

### Requirement: Network error display
The system SHALL display an error message when network request fails.

#### Scenario: Show error state
- **WHEN** network request fails
- **THEN** system displays error message with retry button

### Requirement: Retry functionality
The system SHALL allow user to retry failed requests by tapping retry button.

#### Scenario: Retry failed request
- **WHEN** user taps retry button
- **THEN** system re-attempts the network request
