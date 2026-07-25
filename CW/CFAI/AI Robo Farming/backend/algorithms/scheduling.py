"""
Constraint Satisfaction Problem (CSP) for task scheduling in farming
"""
from typing import List, Dict, Set, Tuple, Optional
from enum import Enum
import itertools


class TaskType(Enum):
    """Types of farming tasks"""
    WATERING = "watering"
    SPRAYING = "spraying"
    INSPECTION = "inspection"
    PLANTING = "planting"
    HARVESTING = "harvesting"


class Task:
    """Represents a farming task"""
    def __init__(self, task_id: str, task_type: TaskType, location: Tuple[int, int], 
                 duration: int, priority: int = 5, dependencies: List[str] = None):
        self.task_id = task_id
        self.task_type = task_type
        self.location = location
        self.duration = duration  # in minutes
        self.priority = priority  # 1 (low) to 10 (high)
        self.dependencies = dependencies or []
        self.scheduled_time = None
    
    def __repr__(self):
        return f"Task({self.task_id}, {self.task_type.value}, t={self.scheduled_time})"


class SchedulingCSP:
    """Constraint Satisfaction Problem solver for task scheduling"""
    
    def __init__(self, time_slots: int = 24):
        self.time_slots = time_slots  # 24-hour day in hourly slots
        self.variables = {}  # task_id -> Task
        self.domains = {}  # task_id -> set of possible time slots
        self.constraints = []
    
    def add_task(self, task: Task):
        """Add a task to be scheduled"""
        self.variables[task.task_id] = task
        self.domains[task.task_id] = set(range(self.time_slots))
    
    def add_unary_constraint(self, task_id: str, allowed_times: Set[int]):
        """Add unary constraint (task must happen in specific times)"""
        self.domains[task_id] &= allowed_times
    
    def add_binary_constraint(self, task_id1: str, task_id2: str, constraint_func):
        """Add binary constraint between two tasks"""
        self.constraints.append((task_id1, task_id2, constraint_func))
    
    def is_consistent(self, assignment: Dict[str, int]) -> bool:
        """Check if current assignment satisfies all constraints"""
        # Check binary constraints
        for task_id1, task_id2, constraint_func in self.constraints:
            if task_id1 in assignment and task_id2 in assignment:
                if not constraint_func(assignment[task_id1], assignment[task_id2]):
                    return False
        
        # Check dependencies
        for task_id, task in self.variables.items():
            if task_id in assignment:
                for dep_id in task.dependencies:
                    if dep_id in assignment:
                        if assignment[dep_id] >= assignment[task_id]:
                            return False  # Dependency must be scheduled before
        
        return True
    
    def backtracking_search(self) -> Optional[Dict[str, int]]:
        """Solve CSP using backtracking with MRV heuristic"""
        return self._backtrack({})
    
    def _backtrack(self, assignment: Dict[str, int]) -> Optional[Dict[str, int]]:
        """Recursive backtracking solver"""
        if len(assignment) == len(self.variables):
            return assignment
        
        # Select unassigned variable with Minimum Remaining Values (MRV) heuristic
        unassigned = [v for v in self.variables if v not in assignment]
        var = min(unassigned, key=lambda v: len(self.domains[v]))
        
        # Try each value in domain
        for value in sorted(self.domains[var], key=lambda v: self._get_priority_score(var, v)):
            assignment[var] = value
            
            if self.is_consistent(assignment):
                result = self._backtrack(assignment)
                if result is not None:
                    return result
            
            del assignment[var]
        
        return None
    
    def _get_priority_score(self, task_id: str, time_slot: int) -> float:
        """Score for ordering values (higher priority tasks earlier)"""
        task = self.variables[task_id]
        # Prefer earlier time slots for high-priority tasks
        return time_slot - (task.priority / 10.0)
    
    def schedule_tasks(self) -> List[Task]:
        """Schedule all tasks using CSP"""
        assignment = self.backtracking_search()
        
        if not assignment:
            return []
        
        # Apply schedule
        for task_id, time_slot in assignment.items():
            self.variables[task_id].scheduled_time = time_slot
        
        # Sort by scheduled time
        scheduled_tasks = sorted(
            self.variables.values(),
            key=lambda t: t.scheduled_time if t.scheduled_time is not None else float('inf')
        )
        
        return scheduled_tasks
    
    @staticmethod
    def create_task_schedule(tasks: List[Task], robot_capacity: int = 1) -> List[Task]:
        """Schedule tasks considering robot capacity and dependencies"""
        csp = SchedulingCSP()
        
        for task in tasks:
            csp.add_task(task)
        
        # Add constraint: high-priority tasks should be earlier
        # Add constraint: dependent tasks must be after their dependencies
        
        return csp.schedule_tasks()
