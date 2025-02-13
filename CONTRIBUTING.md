# Contributing Guidelines

## Branch Naming

All branches should be named after the GitLab issue number they're related to.

```
<issue-number>-<name1>-<name2>-<brief-description>
```

- For example jim working on issue 42:

    ```bash
    git checkout -b 42-jim-configure-logging
    ```

### Important Notes

- Always start your branch name with `<issuenum>-`.
- For issues with multiple contributors, append their names with a hyphen (`-`).

## Commit Message Style

Commit messages should be clear and concise, explaining what changes were made.

```
<action-verb> <what was done> #<issue-number>
```

### Examples

- Ideally start messages with `Add`, `Update`, `Remove`, `Move`, `Create`.
- You can use other verbs if needed.
- Keep your commit messages concise and to the point.

## Merge Requests (MRs)

- Add a description of the changes made.
- Add a link to the issue(s) resolved.
- Assign reviewer(s).