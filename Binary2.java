//infinite array position without taking array lenghth
public class Binary2 {
    public static void main(String args[])
 {
int[] nums={3,4,5,6,7,8,9,14,19,198};
int target=19;
int ans=infinite(nums,target);
 //System.out.println(infinite(nums,target));
 System.out.println(ans);
 }
    static int infinite(int []nums,int target)
    {
       int start=0;
       int end=1;
       //to know box of  numbers
      while(target>nums[end])
      {
       int temp=end+1;
       end=end+(end-start+1)*2;//5
       start=temp;
      }
   return binarysearch( nums,target,start,end);//2 and 5
    }
    static int binarysearch(int[] nums,int target,int start,int end)
    {
   while(start<=end)
    {
   int mid=start+(end-start)/2;
   if(target<nums[mid])
   {
       end=mid-1;
   }
   else if(target>nums[mid])
            {
       start=mid+1;
           }
   else
        {
       return mid;
        }
    }
    return -1;
   }
   }
 

