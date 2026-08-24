from pyspark.sql import SparkSession

spark = SparkSession.builder \
    .appName("GymMembershipJoin") \
    .master("local[*]") \
    .getOrCreate()

members = spark.read.csv(
    "gym_members.csv",
    header=True,
    inferSchema=True
)

plans = spark.read.csv(
    "membership_plans.csv",
    header=True,
    inferSchema=True
)

print("Gym Members Data:")
members.show()

print("Membership Plans Data:")
plans.show()

result = members.join(
    plans,
    members.Plan_ID == plans.Plan_ID,
    "inner"
)

result = result.select(
    members.Name,
    members.Member_ID,
    members.Plan_ID,
    members.Age,
    members.Monthly_Fee,
    plans.Plan_Name,
    plans.Duration_Months,
    plans.Trainer_Access
)

print("Joined Gym Membership Data:")
result.show()

result.write \
    .mode("overwrite") \
    .option("header", True) \
    .csv("gym_membership_output")

print("Joined data successfully written to gym_membership_output")

spark.stop()